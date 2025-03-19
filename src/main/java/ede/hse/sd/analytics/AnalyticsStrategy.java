package ede.hse.sd.analytics;

import ede.hse.sd.operation.Operation;

import java.time.LocalDate;
import java.util.List;

public interface AnalyticsStrategy {
    String analyze(List<Operation> operations, LocalDate from, LocalDate to);
}