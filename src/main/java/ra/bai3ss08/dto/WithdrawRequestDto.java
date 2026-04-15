package ra.bai3ss08.dto;

import ra.bai3ss08.validator.MultipleOfTenThousand;

public class WithdrawRequestDto {

    @MultipleOfTenThousand
    private Long withdrawAmount;

    // Getter & Setter
    public Long getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}
