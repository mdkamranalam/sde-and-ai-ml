package in.mdkamranalam.fitnessStudioManagementSystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import in.mdkamranalam.fitnessStudioManagementSystem.dto.CMemberInfo;
import in.mdkamranalam.fitnessStudioManagementSystem.dto.IMemberInfo;
import in.mdkamranalam.fitnessStudioManagementSystem.dto.MembershipTierStats;
import in.mdkamranalam.fitnessStudioManagementSystem.entity.Member;
import jakarta.transaction.Transactional;

public interface MemberRepository extends JpaRepository<Member, Long> {

    @Query("""
                SELECT
                    m.id as id,
                    m.name as name,
                    m.email as email
                FROM Member m
            """)
    List<IMemberInfo> getAllMembers();

    @Query("""
                SELECT
                    new in.mdkamranalam.fitnessStudioManagementSystem.dto.CMemberInfo(
                        m.id,
                        m.name
                    )
                FROM Member m
            """)
    List<CMemberInfo> getAllMemberConcrete();

    @Query("""
                SELECT new in.mdkamranalam.fitnessStudioManagementSystem.dto.MembershipTierStats(
                    m.membershipTier,
                    COUNT(m)
                )
                FROM Member m
                WHERE m.membershipTier IS NOT NULL
                GROUP BY m.membershipTier
                ORDER BY COUNT(m) DESC
            """)
    List<MembershipTierStats> getMembershipTierStats();

    @Modifying
    @Transactional
    @Query("""
                UPDATE Member m
                SET m.name = :name
                WHERE m.id = :id
            """)
    int updateMemberById(@Param("id") Long id, @Param("name") String name);

    @Query("""
                SELECT DISTINCT m
                FROM Member m
                LEFT JOIN FETCH m.bookings
            """)
    List<Member> getAllMemberWithSessionBookings();
}
