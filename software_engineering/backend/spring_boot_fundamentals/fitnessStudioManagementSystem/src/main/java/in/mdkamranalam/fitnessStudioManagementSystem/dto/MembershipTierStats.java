package in.mdkamranalam.fitnessStudioManagementSystem.dto;

import in.mdkamranalam.fitnessStudioManagementSystem.entity.type.MembershipTier;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
@AllArgsConstructor
public class MembershipTierStats {

    private final MembershipTier membershipTier;

    private final Long count;
}