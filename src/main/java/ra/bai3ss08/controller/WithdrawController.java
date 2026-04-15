package ra.bai3ss08.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import ra.bai3ss08.dto.WithdrawRequestDto;

@Controller
@RequestMapping("/withdraw")
public class WithdrawController {

    @GetMapping("/form")
    public String showForm(Model model) {
        model.addAttribute("withdrawRequestDto", new WithdrawRequestDto());
        return "withdraw-form";
    }

    @PostMapping("/submit")
    public String submitWithdraw(@Valid @ModelAttribute("withdrawRequestDto") WithdrawRequestDto dto,
                                 BindingResult bindingResult,
                                 Model model) {
        if (bindingResult.hasErrors()) {
            return "withdraw-form"; // quay lại form nếu có lỗi
        }
        model.addAttribute("message", "Yêu cầu rút tiền hợp lệ!");
        return "withdraw-success";
    }
}
