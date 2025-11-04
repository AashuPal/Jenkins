package in.aashu.basic;


import org.testng.annotations.*;

public class TestNGAnnotation {

    // -------- SUITE LEVEL -------------
    @BeforeSuite
    public void beforeSuite() {
        System.out.println("🟢 @BeforeSuite → Setup system properties or global config");
    }

    @AfterSuite
    public void afterSuite() {
        System.out.println("🔴 @AfterSuite → Cleanup or generate final report");
    }

    // -------- TEST LEVEL -------------
    @BeforeTest
    public void beforeTest() {
        System.out.println("🟢 @BeforeTest → Initialize WebDriver or test data");
    }

    @AfterTest
    public void afterTest() {
        System.out.println("🔴 @AfterTest → Close browser or connection");
    }

    // -------- CLASS LEVEL -------------
    @BeforeClass
    public void beforeClass() {
        System.out.println("🟢 @BeforeClass → Runs before first test method in class");
    }

    @AfterClass
    public void afterClass() {
        System.out.println("🔴 @AfterClass → Runs after all test methods in class");
    }

    // -------- METHOD LEVEL -------------
    @BeforeMethod
    public void beforeMethod() {
        System.out.println("🟢 @BeforeMethod → Runs before each @Test method");
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("🔴 @AfterMethod → Runs after each @Test method");
    }

    // -------- DATA PROVIDER -------------
    @DataProvider(name = "userData")
    public Object[][] provideData() {
        return new Object[][] {
                {"Aashu", "1234"},
                {"Pal", "5678"}
        };
    }

    // -------- PARAMETER + OPTIONAL -------------
    @Parameters({"browser"})
    @BeforeTest
    public void setup(@Optional("chrome") String browser) {
        System.out.println("🌐 Browser parameter received: " + browser);
    }

    // -------- TEST METHODS -------------

    @Test(priority = 1, groups = "smoke")
    public void loginTest() {
        System.out.println("✅ Executing login test");
    }

    @Test(priority = 2, dependsOnMethods = "loginTest", groups = "regression")
    public void dashboardTest() {
        System.out.println("✅ Executing dashboard test (depends on login)");
    }

    @Test(priority = 3, dataProvider = "userData", groups = "data")
    public void userDataTest(String username, String password) {
        System.out.println("👤 User: " + username + ", Password: " + password);
    }

    @Test(enabled = false)
    public void skippedTest() {
        System.out.println("❌ This test will be skipped");
    }
}

