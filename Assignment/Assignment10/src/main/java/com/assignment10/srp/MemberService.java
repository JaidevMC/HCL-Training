package com.assignment10.srp;

public class MemberService {

    private final MemberValidator memberValidator;
    private final MemberRepository memberRepository;
    private final EmailService emailService;

    public MemberService() {
        this.memberValidator = new MemberValidator();
        this.memberRepository = new MemberRepository();
        this.emailService = new EmailService();
    }

    public void registerMember(String name, String email) {

        memberValidator.validate(name, email);

        memberRepository.save(name, email);

        emailService.sendWelcomeEmail(email);
    }
}