package org.bankmanagementapp.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TransferRequest {
	
	private String senderAccountNumber;
	private String receiverAccountNumber;
	private Double amount;
}
