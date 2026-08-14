package com.meta.memo.Controller;

import com.meta.memo.dto.MemoRequestDto;
import com.meta.memo.dto.MemoResponseDto;
import com.meta.memo.service.MemoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/memos")
@RestController
public class MemoController {

    private final MemoService memoService;

    public MemoController(MemoService memoService) {
        this.memoService = memoService;
    }

    // 메모 생성
    @PostMapping
    public MemoResponseDto createMemo(
            @RequestBody MemoRequestDto memoRequestDto) {

        return memoService.createMemo(memoRequestDto);
    }

    // 메모 전체 조회
    @GetMapping
    public List<MemoResponseDto> getMemos() {

        return memoService.getMemos();
    }

    // 메모 수정
    @PutMapping("{id}")
    public Long updateMemo(
            @PathVariable Long id,
            @RequestBody MemoRequestDto memoRequestDto) {

        return memoService.updateMemo(
                id,
                memoRequestDto
        );
    }

    // 메모 삭제
    @DeleteMapping("{id}")
    public Long deleteMemo(
            @PathVariable Long id) {

        return memoService.deleteMemo(id);
    }
}