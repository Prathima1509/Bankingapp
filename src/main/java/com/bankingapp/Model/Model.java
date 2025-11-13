package com.bankingapp.Model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Random;

import com.bankingapp.utils.Credentials;

public class Model {
	private int uid;
	private String uname;
	private String password;
	private String npassword;
	private int accno;
	private String email;
	private long phn;
	private int balance;
	private int receiverAccno;
	private int amount;
	private int age;
	private int loanAmount;
	private Connection con;
	private PreparedStatement pstmt;
	private ResultSet res;
	private PreparedStatement pstmt1;
	private PreparedStatement pstmt2;
	public String getUname() {
		return uname;
	}
	public int getUid() {
		return uid;
	}
	public void setUid(int uid) {
		this.uid = uid;
	}
	public void setUname(String uname) {
		this.uname = uname;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public int getAccno() {
		return accno;
	}
	public void setAccno(int accno) {
		this.accno = accno;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public long getPhn() {
		return phn;
	}
	public void setPhn(long phn) {
		this.phn = phn;
	}
	public int getBalance() {
		return balance;
	}
	public void setBalance(int balance) {
		this.balance = balance;
		
	}
	public String getNpassword() {
		return npassword;
	}
	public void setNpassword(String npassword) {
		this.npassword = npassword;
	}
	public int getReceiverAccno() {
		return receiverAccno;
	}
	public void setReceiverAccno(int receiverAccno) {
		this.receiverAccno = receiverAccno;
	}
	public int getAmount() {
		return amount;
	}
	public void setAmount(int amount) {
		this.amount = amount;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public int getLoanAmount() {
		return loanAmount;
	}
	public void setLoanAmount(int loanAmount) {
		this.loanAmount = loanAmount;
	}
	public Model() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection(Credentials.url,Credentials.uname,Credentials.pwd);	
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	public boolean registerUser() {
		try {
			String sql="insert into bankapp(uname,accno,email,phone,balance,password) values(?,?,?,?,?,?)";
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, uname);
			pstmt.setInt(2, accno);
			pstmt.setString(3, email);
			pstmt.setLong(4, phn);
			pstmt.setInt(5, balance);
			pstmt.setString(6,password);
			int x = pstmt.executeUpdate();
			if(x>0) {
				return true;
			}
			else {
				return false;
			}
		}
		catch(Exception e) {
			return false;
		}
	}
	 public boolean loginUser() {
	        try {
	            String sql = "SELECT * FROM bankapp WHERE uname = ? AND password = ?";
	            pstmt = con.prepareStatement(sql);
	            pstmt.setString(1, uname);
	            pstmt.setString(2, password);
	            res = pstmt.executeQuery();

//	            return res.next(); 
	            if(res.next()==true) {
	            	accno=res.getInt("accno");
	            	return true;
	            }
	            else {
	            	return false;
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	            return false;
	        }
	    }
	 public boolean updateUser() {
		 try {
			 String sql="update bankapp set balance=? where uname=?";
			 pstmt1 = con.prepareStatement(sql);
			 pstmt1.setString(2, uname);
			 pstmt1.setInt(1, balance);
			 int x = pstmt1.executeUpdate();
			 if(x>0) {
					return true;
				}
				else {
					return false;
				}
		 }
		 catch(Exception e) {
			 return false;
		 }
	 }
	 public boolean deleteUser() {
		 try {
			 String sql="delete from bankapp where uid=?";
			 pstmt2 = con.prepareStatement(sql);
			 pstmt2.setInt(1, uid);
			 int x = pstmt2.executeUpdate();
			 if(x>0) {
					return true;
				}
				else {
					return false;
				}
			 
		 }
		 catch(Exception e) {
			 return false;
		 }
	 }
	 public boolean fetchBalance() {
		 try {
			 String query="select balance from bankapp where accno=?";
			 pstmt=con.prepareStatement(query);
			 pstmt.setInt(1, accno);
			 res=pstmt.executeQuery();
			 while(res.next()==true) {
				 balance=res.getInt("balance");
			 }
			 return true;
		 }
		 catch(Exception e) {
			 return false;
		 }
	 }
	 public boolean changePassword() {
		 try {
			 String sql="update bankapp set password=? where accno=? and password=?";
			 pstmt=con.prepareStatement(sql);
			 pstmt.setString(1, npassword);
			 pstmt.setInt(2, accno);
			 pstmt.setString(3, password);
			 int x = pstmt.executeUpdate();
			 if(x>0) {
				 return true;
			 }
			 else {
				 return false;
			 }
		 }
		 catch(Exception e) {
			 return false;
		 }
	 }
	 public String transferAmount(int fromAcc, int toAcc, int amount) {
	        Connection con = null;
	        PreparedStatement pstmt = null;
	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/serv_project", "root", "0915");

	            con.setAutoCommit(false); // start transaction

	            // Check sender account
	            String checkSql = "SELECT balance, uname FROM bankapp WHERE accno = ?";
	            pstmt = con.prepareStatement(checkSql);
	            pstmt.setInt(1, fromAcc);
	            ResultSet fromRs = pstmt.executeQuery();

	            if (!fromRs.next()) return "Sender account not found!";

	            int fromBalance = fromRs.getInt("balance");
	            String fromName = fromRs.getString("uname");

	            if (fromBalance < amount) return "Insufficient balance in sender account!";

	            // Check receiver account
	            pstmt = con.prepareStatement(checkSql);
	            pstmt.setInt(1, toAcc);
	            ResultSet toRs = pstmt.executeQuery();

	            if (!toRs.next()) return "Receiver account not found!";

	            int toBalance = toRs.getInt("balance");
	            String toName = toRs.getString("uname");

	            // Update balances
	            String updateFrom = "UPDATE bankapp SET balance = ? WHERE accno = ?";
	            pstmt = con.prepareStatement(updateFrom);
	            pstmt.setInt(1, fromBalance - amount);
	            pstmt.setInt(2, fromAcc);
	            pstmt.executeUpdate();

	            String updateTo = "UPDATE bankapp SET balance = ? WHERE accno = ?";
	            pstmt = con.prepareStatement(updateTo);
	            pstmt.setInt(1, toBalance + amount);
	            pstmt.setInt(2, toAcc);
	            pstmt.executeUpdate();

	            con.commit(); // commit transaction

	            return "Transfer Successful!<br>"
	                    + "<b>From:</b> " + fromName + " (A/C " + fromAcc + ")<br>"
	                    + "<b>To:</b> " + toName + " (A/C " + toAcc + ")<br>"
	                    + "<b>Amount Transferred:</b> ₹" + amount + "<br>"
	                    + "<b>New Sender Balance:</b> ₹" + (fromBalance - amount);

	        } catch (Exception e) {
	            try {
	                if (con != null) con.rollback();
	            } catch (Exception ignored) {}
	            return "Transaction Failed: " + e.getMessage();
	        } finally {
	            try { if (pstmt != null) pstmt.close(); } catch (Exception ignored) {}
	            try { if (con != null) con.close(); } catch (Exception ignored) {}
	        }
	    }
	 public boolean applyLoan() {
		    try {
		        if (age < 21 || age > 60) {
		            return false;
		        }
		        if (con == null || con.isClosed()) {
		            Class.forName("com.mysql.cj.jdbc.Driver");
		            con = DriverManager.getConnection(Credentials.url, Credentials.uname, Credentials.pwd);
		        }
		        String sql = "INSERT INTO loans (uname, accno, age, loan_amount, status) VALUES (?, ?, ?, ?, ?)";
		        pstmt = con.prepareStatement(sql);
		        pstmt.setString(1, uname);
		        pstmt.setInt(2, accno);
		        pstmt.setInt(3, age);
		        pstmt.setInt(4, loanAmount);
		        pstmt.setString(5, "Approved");
		        int rows = pstmt.executeUpdate();
		        return rows > 0;
		    } catch (Exception e) {
		        return false;
		    }
		}
	 public int getCibilScore() {
		 Random rand = new Random();
		    int min = 630;
		    int max = 760;
		    int score = rand.nextInt(max - min + 1) + min;
		    return score;
	 }

}
