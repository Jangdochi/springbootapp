package com.employee.api.service.Impl;

import com.employee.api.dto.DepartmentDto;
import com.employee.api.entity.Department;
import com.employee.api.exception.ResourceNotFoundException;
import com.employee.api.mapper.DepartmentMapper;
import com.employee.api.repository.DepartmentRepository;
import com.employee.api.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.function.Supplier;

import static com.employee.api.service.common.CommonService.getResourceNotFoundExceptionSupplier;

@Service
@Transactional
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {
    private final DepartmentRepository departmentRepository;
    @Override
    public DepartmentDto createDepartment(DepartmentDto departmentDto) {
        //DTO -> Entity
        Department department = DepartmentMapper.mapToDepartment(departmentDto);
        //등록처리
        Department savedDepartment = departmentRepository.save(department);
        //등록된 Entity -> DTO 변환
        return DepartmentMapper.mapToDepartmentDto(savedDepartment);
    }
    @Override
    public DepartmentDto getDepartmentById(Long departmentId) {
        return departmentRepository.findById(departmentId)
                //.map(department -> DepartmentMapper.mapToDepartmentDto(department)
                .map(DepartmentMapper::mapToDepartmentDto)
                .orElseThrow(getResourceNotFoundExceptionSupplier("Department is not exists with a given id: ", departmentId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<DepartmentDto> getAllDepartments() {
        List<Department> departments = departmentRepository.findAll();
        //List<Department> => stream<Department>
        return departments.stream()
                //.map(department -> DepartmentMapper.mapToDepartmentDto(department))
                .map(DepartmentMapper::mapToDepartmentDto)
                .toList();
    }

    @Override
    public DepartmentDto updateDepartment(Long departmentId, DepartmentDto updatedDepartment) {
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Department is not exists with a given id:"+ departmentId, HttpStatus.NOT_FOUND)
                );
        //setter호출
        department.setDepartmentName(updatedDepartment.getDepartmentName());
        department.setDepartmentDescription(updatedDepartment.getDepartmentDescription());

        //Department savedDepartment = departmentRepository.save(department);

        return DepartmentMapper.mapToDepartmentDto(department);
    }
    @Override
    public void deleteDepartment(Long departmentId) {
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(getResourceNotFoundExceptionSupplier(
                        "Department is not exists with a given id:", departmentId)
                );
        departmentRepository.delete(department);
    }
}
