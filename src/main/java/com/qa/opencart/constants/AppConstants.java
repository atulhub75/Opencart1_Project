package com.qa.opencart.constants;

import java.util.Arrays;
import java.util.List;

public class AppConstants {

	private AppConstants() {}
	
	public final static String CONFIG_FILE_PATH="./src/test/Resources/config/config.properties";
	
	public final static String LOGIN_PAGE_TITLE= "Account Login";
	public final static String ACCOUNT_PAGE_TITLE= "My Account";
	
	public final static String LOGIN_PAGE_FRACTION_URL="route=account/login";
	public final static String ACC_PAGE_FRACTION_URL="route=account/account";
	
	
	public final static List<String> ACC_PAGE_HEADERS_LIST=
			Arrays.asList("My Account","My Orders","My Affiliate Account","Newsletter");
	
}
