package ede.hse.sd.export;

import ede.hse.sd.dto.DataDto;

public interface DataVisitor {
    void visit(DataDto data, String filePath);
}