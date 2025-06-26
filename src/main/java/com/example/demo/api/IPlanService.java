package com.example.demo.api;

import com.example.demo.dto.ServiceInfoDTO;
import com.example.demo.dto.TaskInfoDTO;

import java.util.List;
import java.util.Map;

public interface IPlanService {

    /**
     * 输入
     *
     * @param serviceInfoDTOList
     * @param taskInfoDTOList
     * @return
     */
    Map<String, List<TaskInfoDTO>> plan(List<ServiceInfoDTO> serviceInfoDTOList, List<TaskInfoDTO> taskInfoDTOList);

}
