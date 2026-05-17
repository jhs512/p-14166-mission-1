package com.mysite.sbb.answer;




import com.mysite.sbb.question.Question;
import com.mysite.sbb.question.QuestionRepository;
import com.mysite.sbb.question.QuestionService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@Controller
@RequiredArgsConstructor
@RequestMapping("/answer")
public class AnswerController {
    private final QuestionService questionService;

    @PostMapping("/create/{id}")
    @Transactional
    public String createAnswer(@PathVariable Integer id, @RequestParam(value="content") String content) {
        Question question = questionService.getQuestion(id);
        question.addAnswer(content);
        return String.format("redirect:/question/detail/%s", id);
    }
}