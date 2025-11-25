package QKART_SANITY_LOGIN.Module1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchResult {
    WebElement parentElement;

    public SearchResult(WebElement SearchResultElement) {
        this.parentElement = SearchResultElement;
    }

    /*
<<<<<<< ours
     * Return title of the parentElement denoting the card content section of a search result
     */
    public String getTitleofResult() {
        String titleOfSearchResult = "";
        // TODO: CRIO_TASK_MODULE_TEST_AUTOMATION - TEST CASE 03: MILESTONE 1
        WebElement titleOfSearch =
                parentElement.findElement(By.xpath("//p[text()='YONEX Smash Badminton Racquet']"));
        String text = titleOfSearch.getText();
        titleOfSearchResult = text;
        // Find the element containing the title (product name) of the search result and
        // assign the extract title text to titleOfSearchResult
=======
     * Return title of the parentElement denoting the card content section of a
     * search result
     */
    public String getTitleofResult() {
        String titleOfSearchResult = "";
>>>>>>> theirs
        return titleOfSearchResult;
    }

    /*
     * Return Boolean denoting if the open size chart operation was successful
     */
    public Boolean openSizechart() {
        try {

            // TODO: CRIO_TASK_MODULE_TEST_AUTOMATION - TEST CASE 04: MILESTONE 2
            WebElement open = parentElement.findElement(By.xpath(".//button[text()='Size chart']"));
            open.click();
            Thread.sleep(2000);
            // Find the link of size chart in the parentElement and click on it
            return true;
        } catch (Exception e) {
            System.out.println("Exception while opening Size chart: " + e.getMessage());
            return false;
        }
    }

    /*
     * Return Boolean denoting if the close size chart operation was successful
     */
    public Boolean closeSizeChart(WebDriver driver) {
        try {
            Thread.sleep(2000);
            Actions action = new Actions(driver);

            // Clicking on "ESC" key closes the size chart modal
            action.sendKeys(Keys.ESCAPE);
            action.perform();
            Thread.sleep(2000);
            return true;
        } catch (Exception e) {
            System.out.println("Exception while closing the size chart: " + e.getMessage());
            return false;
        }
    }

    /*
     * Return Boolean based on if the size chart exists
     */
    public Boolean verifySizeChartExists() {
        Boolean status = false;
        try {
<<<<<<< ours
            // TODO: CRIO_TASK_MODULE_TEST_AUTOMATION - TEST CASE 04: MILESTONE 2
            WebElement sizeChart =
                    parentElement.findElement(By.xpath(".//button[text()='Size chart']"));

            if(sizeChart.isDisplayed()){
                String textOfSizeChart = sizeChart.getText();
                if(textOfSizeChart.equalsIgnoreCase("SIZE CHART"))
                 status = true;
            }
            

            /*
             * Check if the size chart element exists. If it exists, check if the text of the
             * element is "SIZE CHART". If the text "SIZE CHART" matches for the element, set status
             * = true , else set to false
=======
            /*
             * Check if the size chart element exists. If it exists, check if the text of
             * the element is "SIZE CHART". If the text "SIZE CHART" matches for the
             * element, set status = true , else set to false
>>>>>>> theirs
             */
            return status;
        } catch (Exception e) {
            return status;
        }
    }

    /*
<<<<<<< ours
     * Return Boolean if the table headers and body of the size chart matches the expected values
     */
    public Boolean validateSizeChartContents(List<String> expectedTableHeaders,
            List<List<String>> expectedTableBody, WebDriver driver) {
        Boolean status = true;
        try {
            // TODO: CRIO_TASK_MODULE_TEST_AUTOMATION - TEST CASE 04: MILESTONE 2

            for(int i=0;i<expectedTableHeaders.size();i++){

                String tableHead = expectedTableHeaders.get(i);

                int col = i+1;

                WebElement tableHeading = driver.findElement(By.xpath("//table/thead/tr/th["+col+"]"));
                String name = tableHeading.getText();
            if(!name.equals(tableHead)){
                status =false;
            }

            }

            for(int i =0 ; i<expectedTableBody.size();i++){
                List<String> list = expectedTableBody.get(i);

                for(int j =0;j<list.size();j++){
                   String tableContent = list.get(j);
                   int row = i+1;
                   int colm = j+1;

                   WebElement tableData = driver.findElement(By.xpath("//table/tbody/tr["+row+"]/td["+colm+"]"));
                   String name2=  tableData.getText();

                   if(!name2.equals(tableContent)){
                    status = false;

                   }
                }
            }

            



            /*
             * Locate the table element when the size chart modal is open
             * 
             * 
             * Validate that the contents of expectedTableHeaders is present as the table header in
             * the same order
             * 
             * Validate that the contents of expectedTableBody are present in the table body in the
             * same order
=======
     * Return Boolean if the table headers and body of the size chart matches the
     * expected values
     */
    public Boolean validateSizeChartContents(List<String> expectedTableHeaders, List<List<String>> expectedTableBody,
            WebDriver driver) {
        Boolean status = true;
        try {
            /*
             * Locate the table element when the size chart modal is open
             * 
             * Validate that the contents of expectedTableHeaders is present as the table
             * header in the same order
             * 
             * Validate that the contents of expectedTableBody are present in the table body
             * in the same order
>>>>>>> theirs
             */
            return status;

        } catch (Exception e) {
            System.out.println("Error while validating chart contents");
            return false;
        }
    }

    /*
     * Return Boolean based on if the Size drop down exists
     */
    public Boolean verifyExistenceofSizeDropdown(WebDriver driver) {
        Boolean status = false;
<<<<<<< ours
        List<WebElement> listOfSizeDropDown ;
        try {
            // TODO: CRIO_TASK_MODULE_TEST_AUTOMATION - TEST CASE 04: MILESTONE 2
            listOfSizeDropDown = driver.findElements(By.id("uncontrolled-native"));

            for(WebElement ele : listOfSizeDropDown){
                if(ele.isDisplayed()){
                    status = true;
                }
            }

            // If the size dropdown exists and is displayed return true, else return false
=======
        try {
>>>>>>> theirs
            return status;
        } catch (Exception e) {
            return status;
        }
    }
<<<<<<< ours
}
=======
}
>>>>>>> theirs
