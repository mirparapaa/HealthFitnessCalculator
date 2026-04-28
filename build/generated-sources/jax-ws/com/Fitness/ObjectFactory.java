
package com.Fitness;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.Fitness package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _DetermineAge_QNAME = new QName("http://healthfitness.org/", "determineAge");
    private final static QName _CalculateBodyFatPercentageResponse_QNAME = new QName("http://healthfitness.org/", "calculateBodyFatPercentageResponse");
    private final static QName _CalculateBMI_QNAME = new QName("http://healthfitness.org/", "calculateBMI");
    private final static QName _DetermineAgeResponse_QNAME = new QName("http://healthfitness.org/", "determineAgeResponse");
    private final static QName _CalculateMenstrualCycle_QNAME = new QName("http://healthfitness.org/", "calculateMenstrualCycle");
    private final static QName _CalculateCaloriesBurnRate_QNAME = new QName("http://healthfitness.org/", "calculateCaloriesBurnRate");
    private final static QName _CalculateCaloriesBurnRateResponse_QNAME = new QName("http://healthfitness.org/", "calculateCaloriesBurnRateResponse");
    private final static QName _RecommendSleepHoursResponse_QNAME = new QName("http://healthfitness.org/", "recommendSleepHoursResponse");
    private final static QName _CalculateBMIResponse_QNAME = new QName("http://healthfitness.org/", "calculateBMIResponse");
    private final static QName _CalculateMenstrualCycleResponse_QNAME = new QName("http://healthfitness.org/", "calculateMenstrualCycleResponse");
    private final static QName _DisplayUserInfo_QNAME = new QName("http://healthfitness.org/", "displayUserInfo");
    private final static QName _DisplayUserInfoResponse_QNAME = new QName("http://healthfitness.org/", "displayUserInfoResponse");
    private final static QName _CalculateBodyFatPercentage_QNAME = new QName("http://healthfitness.org/", "calculateBodyFatPercentage");
    private final static QName _RecommendSleepHours_QNAME = new QName("http://healthfitness.org/", "recommendSleepHours");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.Fitness
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link CalculateCaloriesBurnRate }
     * 
     */
    public CalculateCaloriesBurnRate createCalculateCaloriesBurnRate() {
        return new CalculateCaloriesBurnRate();
    }

    /**
     * Create an instance of {@link CalculateCaloriesBurnRateResponse }
     * 
     */
    public CalculateCaloriesBurnRateResponse createCalculateCaloriesBurnRateResponse() {
        return new CalculateCaloriesBurnRateResponse();
    }

    /**
     * Create an instance of {@link RecommendSleepHoursResponse }
     * 
     */
    public RecommendSleepHoursResponse createRecommendSleepHoursResponse() {
        return new RecommendSleepHoursResponse();
    }

    /**
     * Create an instance of {@link CalculateBMIResponse }
     * 
     */
    public CalculateBMIResponse createCalculateBMIResponse() {
        return new CalculateBMIResponse();
    }

    /**
     * Create an instance of {@link CalculateMenstrualCycleResponse }
     * 
     */
    public CalculateMenstrualCycleResponse createCalculateMenstrualCycleResponse() {
        return new CalculateMenstrualCycleResponse();
    }

    /**
     * Create an instance of {@link DisplayUserInfo }
     * 
     */
    public DisplayUserInfo createDisplayUserInfo() {
        return new DisplayUserInfo();
    }

    /**
     * Create an instance of {@link DisplayUserInfoResponse }
     * 
     */
    public DisplayUserInfoResponse createDisplayUserInfoResponse() {
        return new DisplayUserInfoResponse();
    }

    /**
     * Create an instance of {@link CalculateBodyFatPercentage }
     * 
     */
    public CalculateBodyFatPercentage createCalculateBodyFatPercentage() {
        return new CalculateBodyFatPercentage();
    }

    /**
     * Create an instance of {@link RecommendSleepHours }
     * 
     */
    public RecommendSleepHours createRecommendSleepHours() {
        return new RecommendSleepHours();
    }

    /**
     * Create an instance of {@link DetermineAge }
     * 
     */
    public DetermineAge createDetermineAge() {
        return new DetermineAge();
    }

    /**
     * Create an instance of {@link CalculateBodyFatPercentageResponse }
     * 
     */
    public CalculateBodyFatPercentageResponse createCalculateBodyFatPercentageResponse() {
        return new CalculateBodyFatPercentageResponse();
    }

    /**
     * Create an instance of {@link CalculateBMI }
     * 
     */
    public CalculateBMI createCalculateBMI() {
        return new CalculateBMI();
    }

    /**
     * Create an instance of {@link DetermineAgeResponse }
     * 
     */
    public DetermineAgeResponse createDetermineAgeResponse() {
        return new DetermineAgeResponse();
    }

    /**
     * Create an instance of {@link CalculateMenstrualCycle }
     * 
     */
    public CalculateMenstrualCycle createCalculateMenstrualCycle() {
        return new CalculateMenstrualCycle();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link DetermineAge }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://healthfitness.org/", name = "determineAge")
    public JAXBElement<DetermineAge> createDetermineAge(DetermineAge value) {
        return new JAXBElement<DetermineAge>(_DetermineAge_QNAME, DetermineAge.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CalculateBodyFatPercentageResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://healthfitness.org/", name = "calculateBodyFatPercentageResponse")
    public JAXBElement<CalculateBodyFatPercentageResponse> createCalculateBodyFatPercentageResponse(CalculateBodyFatPercentageResponse value) {
        return new JAXBElement<CalculateBodyFatPercentageResponse>(_CalculateBodyFatPercentageResponse_QNAME, CalculateBodyFatPercentageResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CalculateBMI }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://healthfitness.org/", name = "calculateBMI")
    public JAXBElement<CalculateBMI> createCalculateBMI(CalculateBMI value) {
        return new JAXBElement<CalculateBMI>(_CalculateBMI_QNAME, CalculateBMI.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link DetermineAgeResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://healthfitness.org/", name = "determineAgeResponse")
    public JAXBElement<DetermineAgeResponse> createDetermineAgeResponse(DetermineAgeResponse value) {
        return new JAXBElement<DetermineAgeResponse>(_DetermineAgeResponse_QNAME, DetermineAgeResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CalculateMenstrualCycle }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://healthfitness.org/", name = "calculateMenstrualCycle")
    public JAXBElement<CalculateMenstrualCycle> createCalculateMenstrualCycle(CalculateMenstrualCycle value) {
        return new JAXBElement<CalculateMenstrualCycle>(_CalculateMenstrualCycle_QNAME, CalculateMenstrualCycle.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CalculateCaloriesBurnRate }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://healthfitness.org/", name = "calculateCaloriesBurnRate")
    public JAXBElement<CalculateCaloriesBurnRate> createCalculateCaloriesBurnRate(CalculateCaloriesBurnRate value) {
        return new JAXBElement<CalculateCaloriesBurnRate>(_CalculateCaloriesBurnRate_QNAME, CalculateCaloriesBurnRate.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CalculateCaloriesBurnRateResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://healthfitness.org/", name = "calculateCaloriesBurnRateResponse")
    public JAXBElement<CalculateCaloriesBurnRateResponse> createCalculateCaloriesBurnRateResponse(CalculateCaloriesBurnRateResponse value) {
        return new JAXBElement<CalculateCaloriesBurnRateResponse>(_CalculateCaloriesBurnRateResponse_QNAME, CalculateCaloriesBurnRateResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RecommendSleepHoursResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://healthfitness.org/", name = "recommendSleepHoursResponse")
    public JAXBElement<RecommendSleepHoursResponse> createRecommendSleepHoursResponse(RecommendSleepHoursResponse value) {
        return new JAXBElement<RecommendSleepHoursResponse>(_RecommendSleepHoursResponse_QNAME, RecommendSleepHoursResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CalculateBMIResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://healthfitness.org/", name = "calculateBMIResponse")
    public JAXBElement<CalculateBMIResponse> createCalculateBMIResponse(CalculateBMIResponse value) {
        return new JAXBElement<CalculateBMIResponse>(_CalculateBMIResponse_QNAME, CalculateBMIResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CalculateMenstrualCycleResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://healthfitness.org/", name = "calculateMenstrualCycleResponse")
    public JAXBElement<CalculateMenstrualCycleResponse> createCalculateMenstrualCycleResponse(CalculateMenstrualCycleResponse value) {
        return new JAXBElement<CalculateMenstrualCycleResponse>(_CalculateMenstrualCycleResponse_QNAME, CalculateMenstrualCycleResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link DisplayUserInfo }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://healthfitness.org/", name = "displayUserInfo")
    public JAXBElement<DisplayUserInfo> createDisplayUserInfo(DisplayUserInfo value) {
        return new JAXBElement<DisplayUserInfo>(_DisplayUserInfo_QNAME, DisplayUserInfo.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link DisplayUserInfoResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://healthfitness.org/", name = "displayUserInfoResponse")
    public JAXBElement<DisplayUserInfoResponse> createDisplayUserInfoResponse(DisplayUserInfoResponse value) {
        return new JAXBElement<DisplayUserInfoResponse>(_DisplayUserInfoResponse_QNAME, DisplayUserInfoResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CalculateBodyFatPercentage }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://healthfitness.org/", name = "calculateBodyFatPercentage")
    public JAXBElement<CalculateBodyFatPercentage> createCalculateBodyFatPercentage(CalculateBodyFatPercentage value) {
        return new JAXBElement<CalculateBodyFatPercentage>(_CalculateBodyFatPercentage_QNAME, CalculateBodyFatPercentage.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RecommendSleepHours }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://healthfitness.org/", name = "recommendSleepHours")
    public JAXBElement<RecommendSleepHours> createRecommendSleepHours(RecommendSleepHours value) {
        return new JAXBElement<RecommendSleepHours>(_RecommendSleepHours_QNAME, RecommendSleepHours.class, null, value);
    }

}
