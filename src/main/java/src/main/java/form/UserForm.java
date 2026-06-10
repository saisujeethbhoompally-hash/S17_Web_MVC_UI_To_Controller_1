package src.main.java.form;


public class UserForm {
private String userName;
private String loginID;
private String password;

public String getUserName() {
	return userName;
}
public void setUserName(String userName) {
	this.userName=userName;
}
public String getLoginID() {
	return loginID;
}
public void setLoginID(String loginID) {
	this.loginID = loginID;
}
public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}
@Override
public String toString() {
	return "UserForm [userName=" + userName + ", loginID=" + loginID + ", password=" + password + "]";
}


}
