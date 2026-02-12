package com.wipro.bank.dao;
import java.sql.Connection;
import com.wipro.bank.bean.TransferBean;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;

import com.wipro.bank.util.DBUtil;
public class BankDAO {
public int generateSequenceNumber() {
   Connection connection = DBUtil.getConnection();
   String query = "SELECT  transactionId_seq1.NEXTVAL FROM dual";
   try {
       PreparedStatement ps = connection.prepareStatement(query);
       ResultSet rs = ps.executeQuery();
       if (rs.next()) {
           return rs.getInt(1);
       }
   } catch (SQLException e) {
       e.printStackTrace();
   }
   return 0;
}

public boolean validateAccount(String accountNumber) {

    try {
        Connection connection = DBUtil.getConnection();

        String query = "SELECT Account_Number FROM ACCOUNT_TBL WHERE Account_Number = ?";
        PreparedStatement ps = connection.prepareStatement(query);
        ps.setString(1, accountNumber);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return true;
        }
        return false;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }


}
public float findBalance(String accountNumber) {
    try {
        Connection connection = DBUtil.getConnection();
        String query = "SELECT Balance FROM ACCOUNT_TBL WHERE Account_Number=?";
        PreparedStatement ps = connection.prepareStatement(query);
        ps.setString(1, accountNumber);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return rs.getFloat("Balance");
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return -1;
}

public boolean updateBalance(String accountNumber,float newBalance) {
try {
       Connection connection = DBUtil.getConnection();
       String query = "UPDATE ACCOUNT_TBL SET Balance=? WHERE Account_Number=?";
       PreparedStatement ps = connection.prepareStatement(query);
       ps.setFloat(1, newBalance);
       ps.setString(2, accountNumber);
       int flag=ps.executeUpdate();
       if(flag==1) {
        return true;
       }
       

   } catch (SQLException e) {
       e.printStackTrace();
   }
return false;
}
public boolean TransferMoney(TransferBean transferBean) {
    transferBean.setTransactionID(generateSequenceNumber());
    Connection connection = DBUtil.getConnection();
    String query = "INSERT INTO TRANSFER_TBL VALUES (?,?,?,?,?)";

    try {
        PreparedStatement ps = connection.prepareStatement(query);
        ps.setInt(1, transferBean.getTransactionID());
        ps.setString(2, transferBean.getFromAccountNumber());
        ps.setString(3, transferBean.getToAccountNumber());
        ps.setDate(4, new Date(transferBean.getDateOfTransaction().getTime()));
        ps.setFloat(5, transferBean.getAmount());

        return ps.executeUpdate() == 1;
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false;
}


}
