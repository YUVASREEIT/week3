package Annotationtags;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;


public class annotation {
@BeforeSuite
public void Bs()
{
	System.out.println("BS");
}
@AfterSuite
public void AS()
{
	System.out.println("AS");
}
@BeforeClass
public void BC1()
{
	System.out.println("BC1");
}
@AfterClass
public void AC1()
{
	System.out.println("AC1");
}
@BeforeClass
public void BC2()
{
	System.out.println("BC2");
}
@AfterClass
public void AC2()
{
	System.out.println("AC2");
}
@BeforeMethod
public void BM()
{
	System.out.println("BM");
}
@AfterMethod
public void AM()
{
	System.out.println("AM");
}
@Test
public void TM1()
{
	System.out.println("TM1");
}
@Test
public void TM2()
{
	System.out.println("TM2");
}
}