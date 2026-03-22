package utils;

import org.apache.commons.lang3.RandomStringUtils;

public class RandomUtil {

    public static String getOrGenerateFirstName(String excelVal) {
        return (excelVal == null || excelVal.trim().isEmpty())
                ? "FN" + RandomStringUtils.randomAlphabetic(5)
                : excelVal;
    }

    public static String getOrGenerateMiddleName(String excelVal) {
        return (excelVal == null || excelVal.trim().isEmpty())
                ? "MN" + RandomStringUtils.randomAlphabetic(5)
                : excelVal;
    }

    public static String getOrGenerateLastName(String excelVal) {
        return (excelVal == null || excelVal.trim().isEmpty())
                ? "LN" + RandomStringUtils.randomAlphabetic(5)
                : excelVal;
    }

    public static String getOrGenerateMobile(String excelVal) {
        return (excelVal == null || excelVal.trim().isEmpty())
                ? "9" + RandomStringUtils.randomNumeric(9)
                : excelVal;
    }
    
    public static String getOrGeneratePlaceOfBirth(String excelVal) {
        return (excelVal == null || excelVal.trim().isEmpty())
                ? "PB" + RandomStringUtils.randomAlphabetic(7)
                : excelVal;
    }
    
    
    public static String getOrGenerateFirstIDProofNumber(String excelVal) {
        return (excelVal == null || excelVal.trim().isEmpty())
                ? "9" + RandomStringUtils.randomNumeric(9)
                : excelVal;
    } 
}
