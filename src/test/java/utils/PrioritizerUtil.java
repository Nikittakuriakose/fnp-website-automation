package utils;

import org.testng.IMethodInterceptor;
import org.testng.IMethodInstance;
import org.testng.ITestContext;

import java.util.*;

/**
 * Class Name: PrioritizerUtil
 * Author: Nikitta Kuriakose
 * Description: Utility class that prioritizes TestNG methods based on predefined tag priorities.
 */
public class PrioritizerUtil implements IMethodInterceptor {

    private static final Map<String, Integer> TAG_PRIORITY = new LinkedHashMap<>();
    static {
        // Test Type Priorities
        TAG_PRIORITY.put("critical", 1);
        TAG_PRIORITY.put("smoke", 2);
        TAG_PRIORITY.put("regression", 3);

        // Epics / Modules
        TAG_PRIORITY.put("Flowers", 10);
        TAG_PRIORITY.put("Corporate", 11);
        TAG_PRIORITY.put("HatkeGifts", 12);
        TAG_PRIORITY.put("PickFlowers", 13);
        TAG_PRIORITY.put("HomeDecor", 14);
        TAG_PRIORITY.put("BirthdayGift", 15);
        TAG_PRIORITY.put("Australia", 16);
        TAG_PRIORITY.put("KitchenAndDining", 17);
        TAG_PRIORITY.put("Chocolates", 18);
        TAG_PRIORITY.put("MixedFlowers", 19);
        TAG_PRIORITY.put("RedFlowers", 20);
        TAG_PRIORITY.put("Carnations", 21);
        TAG_PRIORITY.put("Lilies", 22);
        TAG_PRIORITY.put("Roses", 23);
        TAG_PRIORITY.put("FlowerBestSellers", 24);
        TAG_PRIORITY.put("SunFlowers", 25);
        TAG_PRIORITY.put("Her", 26);
        TAG_PRIORITY.put("Bride", 27);
        TAG_PRIORITY.put("Singapore", 28);

        // Specific Functionalities
        TAG_PRIORITY.put("addToCart", 100);
        TAG_PRIORITY.put("enquiry", 101);
        TAG_PRIORITY.put("sorting", 102);
        TAG_PRIORITY.put("reviews", 103);
        TAG_PRIORITY.put("bestSellers", 104);
        TAG_PRIORITY.put("deliveryWithin1Hour", 105);
        TAG_PRIORITY.put("sendGiftToAustralia", 106);
        TAG_PRIORITY.put("sendGiftToAustraliaBasedOnOccasion", 107);
        TAG_PRIORITY.put("navigateBackToHomePage", 108);
        TAG_PRIORITY.put("viewDescription", 109);
        TAG_PRIORITY.put("viewDeliveryInformation", 110);
        TAG_PRIORITY.put("viewInstructions", 111);
        TAG_PRIORITY.put("timeLeftForTodayDelivery", 112);
        TAG_PRIORITY.put("getListOfRedFlowers", 113);
        TAG_PRIORITY.put("navigateToPreviousPage", 114);
        TAG_PRIORITY.put("searchingLiliesThroughSearchBar", 115);
        TAG_PRIORITY.put("settingMinimumPrice", 116);
        TAG_PRIORITY.put("clearingFilter", 117);
        TAG_PRIORITY.put("availableOffers", 118);
        TAG_PRIORITY.put("enlargeImage", 119);
        TAG_PRIORITY.put("similarProducts", 120);
        TAG_PRIORITY.put("visionAndMission", 121);
        TAG_PRIORITY.put("brandSelection", 122);
        TAG_PRIORITY.put("buyWithoutDeliveryDate", 123);
        TAG_PRIORITY.put("addingMultipleItemsInCart", 124);
        TAG_PRIORITY.put("verifyWarningForEmptyName", 125);
        TAG_PRIORITY.put("invalidEmailChcek", 126);
        TAG_PRIORITY.put("productsByArrangement", 127);
        TAG_PRIORITY.put("productsByColor", 128);
        TAG_PRIORITY.put("getCombosFromSingapore", 129);
    }

    /**
     * Method Name: intercept
     * Author: Nikitta Kuriakose
     * Description: Sorts test methods based on tag priority. 
     *              Tie-breaker is class name + method name for deterministic order.
     * Return Type: List<IMethodInstance>
     */
    @Override
    public List<IMethodInstance> intercept(List<IMethodInstance> methods, ITestContext context) {
        methods.sort((m1, m2) -> {
            int p1 = bestTagPriority(m1.getMethod().getGroups());
            int p2 = bestTagPriority(m2.getMethod().getGroups());
            if (p1 != p2) return Integer.compare(p1, p2);

            int c = m1.getMethod().getRealClass().getName()
                      .compareTo(m2.getMethod().getRealClass().getName());
            return (c != 0)
                    ? c
                    : m1.getMethod().getMethodName().compareTo(m2.getMethod().getMethodName());
        });
        return methods;
    }

    /**
     * Method Name: bestTagPriority
     * Author: Nikitta Kuriakose
     * Description: Determines the lowest priority value among the given groups.
     * Return Type: int
     */
    private static int bestTagPriority(String[] groups) {
        if (groups == null || groups.length == 0) {
            return Integer.MAX_VALUE; // no tags -> bottom
        }
        int best = Integer.MAX_VALUE;
        for (String g : groups) {
            Integer p = TAG_PRIORITY.get(normalize(g));
            if (p != null && p < best) best = p;
        }
        return (best == Integer.MAX_VALUE) ? 1000 : best; // unknown tags -> bottom
    }

    /**
     * Method Name: normalize
     * Author: Nikitta Kuriakose
     * Description: Normalizes a string by trimming and converting to lowercase.
     * Return Type: String
     */
    private static String normalize(String s) {
        return s == null ? "" : s.trim().toLowerCase();
    }
}