<!DOCTYPE suite SYSTEM "https://testng.org/testng-1.0.dtd" >
<suite name="Cross_browserTesting" parallel="tests" thread-count="5">

    <test name="ChromeTests">
        <parameter name="browser" value="chrome"/>
        <classes>
            <class name="factorial_pack.CapClass1"/>
            <class name="factorial_pack.CapClass2"/>
            <class name="factorial_pack.CapClass3"/>
            <class name="factorial_pack.CapClass4"/>
        </classes>
    </test>

  

    <test name="EdgeTests">
        <parameter name="browser" value="edge"/>
        <classes>
            <class name="factorial_pack.CapClass5"/>
        </classes>
    </test>

</suite>

