package springBoot.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.*;
import java.util.stream.IntStream;


@Slf4j
@Controller
public class TestController {

    @GetMapping("/")
    public String index(Model model){
        model.addAttribute("msg", "This is my message from controller");
        List<String> myList = Arrays.asList(new String[]{"teddy", "jamie", "alex", "bob", "karl"});
        model.addAttribute("myList", myList);
        return "index";
    }

    @GetMapping("/ex01")
    public String ex01(Model model){
        model.addAttribute("myList", Arrays.asList(new String[]{"teddy", "jamie", "alex", "bob", "karl"}));
        return "/ex01/ex01";
    }

    @GetMapping("/ex02")
    public String ex02(@RequestParam("name") String name, @RequestParam("age") int age, Model model){
        log.info(">>> name: {}", name);
        log.info(">>> age: {}", age);
        TestVO testVO = new TestVO(name, age);
        model.addAttribute("std", testVO);
        return "/ex01/ex02";
    }

    @GetMapping("/ex03")
    public String ex03(Model model) {
        List<String> strList = IntStream.range(1,10)
                .mapToObj(i -> "data" + i)
                .toList();
        log.info(">>> strList: {}", strList);
        model.addAttribute("myStrList", strList);

        Map<String, Integer> map = new HashMap<>();
        map.put("apple", 1800);
        map.put("banana", 1500);
        map.put("kiwi", 3000);
        map.put("cherry", 2500);
        map.put("pineapple", 6000);
        map.put("watermelon", 8000);

        model.addAttribute("myFruitMap", map);


        List<TestVO> testList = new ArrayList<>();
        testList.add(new TestVO("Norris", 4));
        testList.add(new TestVO("Piastri", 81));
        testList.add(new TestVO("Leclerc", 16));
        testList.add(new TestVO("Russell", 63));
        testList.add(new TestVO("Antonelli", 12));
        testList.add(new TestVO("Bearman", 87));
        testList.add(new TestVO("Verstappen", 1));

        model.addAttribute("myF1List", testList);

        return "/ex01/ex03";
    }
}
