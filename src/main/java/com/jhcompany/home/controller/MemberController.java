package com.jhcompany.home.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jhcompany.home.service.MemberService;

import lombok.RequiredArgsConstructor;

@RestController //기존 controller 대신 restcontroller 사용
@RequestMapping("/api/members")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000") //리엑트와의 연결에서 보안 문제를 해결
public class MemberController {

	private final MemberService memberService;
}
