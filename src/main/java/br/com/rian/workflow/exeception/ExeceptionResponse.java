package br.com.rian.workflow.exeception;

import java.util.Date;

public record ExeceptionResponse(Date timeStamp, String message, String details) {
}
