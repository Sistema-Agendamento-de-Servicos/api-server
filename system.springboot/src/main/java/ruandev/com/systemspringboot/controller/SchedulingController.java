package ruandev.com.systemspringboot.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ruandev.com.systemspringboot.dto.scheduling.SchedulingResponseDto;
import ruandev.com.systemspringboot.dto.scheduling.SchedulingPostDto;
import ruandev.com.systemspringboot.dto.scheduling.SchedulingPutDto;
import ruandev.com.systemspringboot.dto.scheduling.SchedulingUpdateStatusDto;
import ruandev.com.systemspringboot.service.SchedulingService;
import ruandev.com.systemspringboot.util.StatusType;

@RestController
@RequestMapping(value = "/schedulings")
@RequiredArgsConstructor
public class SchedulingController {

    private final SchedulingService schedulingService;

    @GetMapping
    public ResponseEntity<Page<SchedulingResponseDto>> findByStatus(@RequestParam StatusType status, Pageable pageable) {
        return ResponseEntity.ok(schedulingService.listByStatus(status, pageable).map(SchedulingResponseDto::from));
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<SchedulingResponseDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(SchedulingResponseDto.from(schedulingService.findByIdOrThrowBadRequestException(id)));
    }

    @PostMapping
    public ResponseEntity<SchedulingResponseDto> save(@Valid @RequestBody SchedulingPostDto schedulingPostDto) {
        return new ResponseEntity<>(SchedulingResponseDto.from(schedulingService.save(schedulingPostDto))
                , HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<Void> replace(@Valid @RequestBody SchedulingPutDto schedulingPutDto) {
        schedulingService.replace(schedulingPutDto);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


    @PostMapping(value = "/update-status")
    public ResponseEntity<Void> updateStatus(@Valid @RequestBody SchedulingUpdateStatusDto schedulingUpdateStatusDTO) {
        schedulingService.updateStatus(schedulingUpdateStatusDTO);
        return new ResponseEntity<>(HttpStatus.ACCEPTED);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        schedulingService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
