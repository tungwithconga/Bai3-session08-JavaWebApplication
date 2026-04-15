package ra.bai3ss08.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MultipleOfTenThousandValidator implements ConstraintValidator<MultipleOfTenThousand, Long> {

    @Override
    public boolean isValid(Long value, ConstraintValidatorContext context) {
        if (value == null) {
            return false; // null không hợp lệ
        }
        if (value < 50000) {
            return false; // nhỏ hơn 50k không hợp lệ
        }
        if (value % 10000 != 0) {
            return false; // không chia hết cho 10k
        }
        return true;
    }
}
