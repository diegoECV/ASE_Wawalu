package vallegrende.edu.pe.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vallegrende.edu.pe.backend.model.Program;
import vallegrende.edu.pe.backend.repository.ProgramRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProgramService {

    private final ProgramRepository programRepository;

    public List<Program> getAllPrograms() {
        return programRepository.findAll();
    }

    public Optional<Program> getProgramById(Integer id) {
        return programRepository.findById(id);
    }

    @Transactional
    public Program createProgram(Program program) {
        return programRepository.save(program);
    }

    @Transactional
    public Program updateProgram(Integer id, Program programDetails) {
        return programRepository.findById(id)
            .map(program -> {
                program.setName(programDetails.getName());
                program.setDescription(programDetails.getDescription());
                program.setAgeRange(programDetails.getAgeRange());
                program.setCapacity(programDetails.getCapacity());
                program.setPrice(programDetails.getPrice());
                program.setDurationMonths(programDetails.getDurationMonths());
                program.setSchedule(programDetails.getSchedule());
                program.setRequirements(programDetails.getRequirements());
                program.setActive(programDetails.getActive());
                return programRepository.save(program);
            })
            .orElseThrow(() -> new RuntimeException("Program not found with id " + id));
    }

    @Transactional
    public void deleteProgram(Integer id) {
        programRepository.deleteById(id);
    }
}
