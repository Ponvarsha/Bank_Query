package com.wipro.bank.main;

import com.wipro.bank.bean.TransferBean;
import com.wipro.bank.service.BankService;

public class main {
public static void main(String[] args) {
BankService bankService=new BankService();
System.out.println(bankService.checkBalance("1234567890"));
TransferBean transferBean=new TransferBean(0, null, null, null, 0);
transferBean.setFromAccountNumber("1234567890");
transferBean.setAmount(500);
transferBean.setToAccountNumber("1234567890");
transferBean.setDateOfTransaction(new java.util.Date());
System.out.println(bankService.transfer(transferBean));
}

}