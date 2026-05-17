package com.processador.api.Service;


import com.processador.api.Dto.FornecedorDto;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@Service
public class ExcelService {

    public List<FornecedorDto> lerPlanilha(MultipartFile arquivo) throws Exception {
        List<FornecedorDto> list = new ArrayList<>();
        Workbook workbook = new XSSFWorkbook(arquivo.getInputStream());
        Sheet sheet = workbook.getSheetAt(0);

        for (Row row : sheet) {
            if (row.getRowNum() == 0) continue;
            FornecedorDto dto = new FornecedorDto();
            dto.setRazaoSocial(row.getCell(0).getStringCellValue());
            dto.setCnpj(row.getCell(1).getStringCellValue());
            dto.setCep(row.getCell(2).getStringCellValue());
            list.add(dto);

        }

        workbook.close();
        return list;
    }

}
