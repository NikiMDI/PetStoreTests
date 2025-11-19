package com.nikita.api.Tests;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
        UserTest.class,
        PetTest.class,
        StoreTest.class,
})
public class AllTestsRun {

}
