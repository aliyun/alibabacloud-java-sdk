// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TicketQueryProductResponseBody extends TeaModel {
    /**
     * <p>The data.</p>
     */
    @NameInMap("Data")
    public TicketQueryProductResponseBodyData data;

    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>ScenicIdInvalid</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>Invalid ScenicId</p>
     */
    @NameInMap("ErrorMsg")
    public String errorMsg;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>51593418-8C73-5E47-8BA8-3F1D4A00CC0B</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static TicketQueryProductResponseBody build(java.util.Map<String, ?> map) throws Exception {
        TicketQueryProductResponseBody self = new TicketQueryProductResponseBody();
        return TeaModel.build(map, self);
    }

    public TicketQueryProductResponseBody setData(TicketQueryProductResponseBodyData data) {
        this.data = data;
        return this;
    }
    public TicketQueryProductResponseBodyData getData() {
        return this.data;
    }

    public TicketQueryProductResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public TicketQueryProductResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public TicketQueryProductResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public TicketQueryProductResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class TicketQueryProductResponseBodyDataProductBuyRuleAheadBuyTimePointRule extends TeaModel {
        /**
         * <p>The anchor type. Valid values: 1: fixed time, 2: selected travel date, 3: ticketing time, 4: validity expiration date.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Anchor")
        public Integer anchor;

        /**
         * <p>The fixed time. This parameter is required when Anchor is set to 1. Format: yyyy-MM-dd.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-01</p>
         */
        @NameInMap("FixedTime")
        public String fixedTime;

        /**
         * <p>The time of day for the offset. Format: HH:MM.</p>
         * 
         * <strong>example:</strong>
         * <p>18:00</p>
         */
        @NameInMap("OffsetDayOfTime")
        public String offsetDayOfTime;

        /**
         * <p>The offset unit. An empty value indicates no offset. Valid values: 1: days, 2: hours, 3: minutes.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("OffsetUnit")
        public Integer offsetUnit;

        /**
         * <p>The offset value.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("OffsetValue")
        public Integer offsetValue;

        public static TicketQueryProductResponseBodyDataProductBuyRuleAheadBuyTimePointRule build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryProductResponseBodyDataProductBuyRuleAheadBuyTimePointRule self = new TicketQueryProductResponseBodyDataProductBuyRuleAheadBuyTimePointRule();
            return TeaModel.build(map, self);
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleAheadBuyTimePointRule setAnchor(Integer anchor) {
            this.anchor = anchor;
            return this;
        }
        public Integer getAnchor() {
            return this.anchor;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleAheadBuyTimePointRule setFixedTime(String fixedTime) {
            this.fixedTime = fixedTime;
            return this;
        }
        public String getFixedTime() {
            return this.fixedTime;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleAheadBuyTimePointRule setOffsetDayOfTime(String offsetDayOfTime) {
            this.offsetDayOfTime = offsetDayOfTime;
            return this;
        }
        public String getOffsetDayOfTime() {
            return this.offsetDayOfTime;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleAheadBuyTimePointRule setOffsetUnit(Integer offsetUnit) {
            this.offsetUnit = offsetUnit;
            return this;
        }
        public Integer getOffsetUnit() {
            return this.offsetUnit;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleAheadBuyTimePointRule setOffsetValue(Integer offsetValue) {
            this.offsetValue = offsetValue;
            return this;
        }
        public Integer getOffsetValue() {
            return this.offsetValue;
        }

    }

    public static class TicketQueryProductResponseBodyDataProductBuyRuleContactRuleContactFieldRule extends TeaModel {
        /**
         * <p>Specifies whether the ID document is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Certificate")
        public Boolean certificate;

        /**
         * <p>The supported ID document types. Valid values: 1: ID card, 2: passport, 3: student ID, 4: military ID, 5: Home Return Permit, 6: Mainland Travel Permit for Taiwan Residents, 7: Exit-Entry Permit for Travelling to and from Hong Kong and Macao, 8: International Seafarer Certificate, 9: Foreign Permanent Resident ID Card, 10: police officer ID, 11: soldier ID, 12: Exit-Entry Permit for Travelling to Taiwan, 13: Exit-Entry Permit for Taiwan, 14: household register, 15: birth certificate, 16: driver&quot;s license, 17: Residence Permit for Hong Kong and Macao Residents, 18: Residence Permit for Taiwan Residents, 1000: other.</p>
         * 
         * <strong>example:</strong>
         * <p>[1, 2]</p>
         */
        @NameInMap("CertificateTypes")
        public java.util.List<Integer> certificateTypes;

        /**
         * <p>Specifies whether the international dialing code is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("DialingCode")
        public Boolean dialingCode;

        /**
         * <p>Specifies whether the email address is required.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Email")
        public Boolean email;

        /**
         * <p>Specifies whether the first name in English is required.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("FirstName")
        public Boolean firstName;

        /**
         * <p>Specifies whether the last name in English is required.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("LastName")
        public Boolean lastName;

        /**
         * <p>Specifies whether the mobile number is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Mobile")
        public Boolean mobile;

        /**
         * <p>Specifies whether the name is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Name")
        public Boolean name;

        public static TicketQueryProductResponseBodyDataProductBuyRuleContactRuleContactFieldRule build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryProductResponseBodyDataProductBuyRuleContactRuleContactFieldRule self = new TicketQueryProductResponseBodyDataProductBuyRuleContactRuleContactFieldRule();
            return TeaModel.build(map, self);
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleContactRuleContactFieldRule setCertificate(Boolean certificate) {
            this.certificate = certificate;
            return this;
        }
        public Boolean getCertificate() {
            return this.certificate;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleContactRuleContactFieldRule setCertificateTypes(java.util.List<Integer> certificateTypes) {
            this.certificateTypes = certificateTypes;
            return this;
        }
        public java.util.List<Integer> getCertificateTypes() {
            return this.certificateTypes;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleContactRuleContactFieldRule setDialingCode(Boolean dialingCode) {
            this.dialingCode = dialingCode;
            return this;
        }
        public Boolean getDialingCode() {
            return this.dialingCode;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleContactRuleContactFieldRule setEmail(Boolean email) {
            this.email = email;
            return this;
        }
        public Boolean getEmail() {
            return this.email;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleContactRuleContactFieldRule setFirstName(Boolean firstName) {
            this.firstName = firstName;
            return this;
        }
        public Boolean getFirstName() {
            return this.firstName;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleContactRuleContactFieldRule setLastName(Boolean lastName) {
            this.lastName = lastName;
            return this;
        }
        public Boolean getLastName() {
            return this.lastName;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleContactRuleContactFieldRule setMobile(Boolean mobile) {
            this.mobile = mobile;
            return this;
        }
        public Boolean getMobile() {
            return this.mobile;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleContactRuleContactFieldRule setName(Boolean name) {
            this.name = name;
            return this;
        }
        public Boolean getName() {
            return this.name;
        }

    }

    public static class TicketQueryProductResponseBodyDataProductBuyRuleContactRule extends TeaModel {
        /**
         * <p>The contact field rule.</p>
         */
        @NameInMap("ContactFieldRule")
        public TicketQueryProductResponseBodyDataProductBuyRuleContactRuleContactFieldRule contactFieldRule;

        public static TicketQueryProductResponseBodyDataProductBuyRuleContactRule build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryProductResponseBodyDataProductBuyRuleContactRule self = new TicketQueryProductResponseBodyDataProductBuyRuleContactRule();
            return TeaModel.build(map, self);
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleContactRule setContactFieldRule(TicketQueryProductResponseBodyDataProductBuyRuleContactRuleContactFieldRule contactFieldRule) {
            this.contactFieldRule = contactFieldRule;
            return this;
        }
        public TicketQueryProductResponseBodyDataProductBuyRuleContactRuleContactFieldRule getContactFieldRule() {
            return this.contactFieldRule;
        }

    }

    public static class TicketQueryProductResponseBodyDataProductBuyRuleCrossOrderBuyQuantityLimitRules extends TeaModel {
        /**
         * <p>The limit day type. Valid values: 1: Order date. 2: Travel date.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("LimitDayType")
        public Integer limitDayType;

        /**
         * <p>The number of limit days. This parameter is specified when the limit period is set to custom days.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        @NameInMap("LimitDays")
        public Integer limitDays;

        /**
         * <p>The limit period. Valid values: 1: Current day. 2: Current week. 3: Current month. 4: Current quarter. 5: Current year. 6: Custom days.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("LimitPeriod")
        public Integer limitPeriod;

        /**
         * <p>The limit quantity type. Valid values: 1: Number of orders. 2: Number of copies.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("LimitQuantityType")
        public Integer limitQuantityType;

        /**
         * <p>The limit type. Valid values: 1: ID card. 2: Mobile phone number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("LimitType")
        public Integer limitType;

        /**
         * <p>The maximum purchase quantity.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("MaxBuyQuantity")
        public Integer maxBuyQuantity;

        public static TicketQueryProductResponseBodyDataProductBuyRuleCrossOrderBuyQuantityLimitRules build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryProductResponseBodyDataProductBuyRuleCrossOrderBuyQuantityLimitRules self = new TicketQueryProductResponseBodyDataProductBuyRuleCrossOrderBuyQuantityLimitRules();
            return TeaModel.build(map, self);
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleCrossOrderBuyQuantityLimitRules setLimitDayType(Integer limitDayType) {
            this.limitDayType = limitDayType;
            return this;
        }
        public Integer getLimitDayType() {
            return this.limitDayType;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleCrossOrderBuyQuantityLimitRules setLimitDays(Integer limitDays) {
            this.limitDays = limitDays;
            return this;
        }
        public Integer getLimitDays() {
            return this.limitDays;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleCrossOrderBuyQuantityLimitRules setLimitPeriod(Integer limitPeriod) {
            this.limitPeriod = limitPeriod;
            return this;
        }
        public Integer getLimitPeriod() {
            return this.limitPeriod;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleCrossOrderBuyQuantityLimitRules setLimitQuantityType(Integer limitQuantityType) {
            this.limitQuantityType = limitQuantityType;
            return this;
        }
        public Integer getLimitQuantityType() {
            return this.limitQuantityType;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleCrossOrderBuyQuantityLimitRules setLimitType(Integer limitType) {
            this.limitType = limitType;
            return this;
        }
        public Integer getLimitType() {
            return this.limitType;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleCrossOrderBuyQuantityLimitRules setMaxBuyQuantity(Integer maxBuyQuantity) {
            this.maxBuyQuantity = maxBuyQuantity;
            return this;
        }
        public Integer getMaxBuyQuantity() {
            return this.maxBuyQuantity;
        }

    }

    public static class TicketQueryProductResponseBodyDataProductBuyRulePerOrderBuyQuantityLimitRule extends TeaModel {
        /**
         * <p>The maximum purchase quantity.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("MaxBuyQuantity")
        public Integer maxBuyQuantity;

        /**
         * <p>The minimum purchase quantity.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("MinBuyQuantity")
        public Integer minBuyQuantity;

        public static TicketQueryProductResponseBodyDataProductBuyRulePerOrderBuyQuantityLimitRule build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryProductResponseBodyDataProductBuyRulePerOrderBuyQuantityLimitRule self = new TicketQueryProductResponseBodyDataProductBuyRulePerOrderBuyQuantityLimitRule();
            return TeaModel.build(map, self);
        }

        public TicketQueryProductResponseBodyDataProductBuyRulePerOrderBuyQuantityLimitRule setMaxBuyQuantity(Integer maxBuyQuantity) {
            this.maxBuyQuantity = maxBuyQuantity;
            return this;
        }
        public Integer getMaxBuyQuantity() {
            return this.maxBuyQuantity;
        }

        public TicketQueryProductResponseBodyDataProductBuyRulePerOrderBuyQuantityLimitRule setMinBuyQuantity(Integer minBuyQuantity) {
            this.minBuyQuantity = minBuyQuantity;
            return this;
        }
        public Integer getMinBuyQuantity() {
            return this.minBuyQuantity;
        }

    }

    public static class TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleCrowdLimitRules extends TeaModel {
        /**
         * <p>The base time type for age calculation. Valid values: 1: order date, 2: travel date.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("AgeBaseTimeType")
        public Integer ageBaseTimeType;

        /**
         * <p>The age calculation method. Valid values: 1: by birthday, 2: by year.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AgeCalculateType")
        public Integer ageCalculateType;

        /**
         * <p>The maximum age for the limit range. A value of null indicates no limit.</p>
         * 
         * <strong>example:</strong>
         * <p>65</p>
         */
        @NameInMap("AgeMax")
        public Integer ageMax;

        /**
         * <p>The minimum age for the limit range. A value of null indicates no limit.</p>
         * 
         * <strong>example:</strong>
         * <p>18</p>
         */
        @NameInMap("AgeMin")
        public Integer ageMin;

        /**
         * <p>The crowd name.</p>
         * 
         * <strong>example:</strong>
         * <p>Adult ticket</p>
         */
        @NameInMap("Name")
        public String name;

        public static TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleCrowdLimitRules build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleCrowdLimitRules self = new TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleCrowdLimitRules();
            return TeaModel.build(map, self);
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleCrowdLimitRules setAgeBaseTimeType(Integer ageBaseTimeType) {
            this.ageBaseTimeType = ageBaseTimeType;
            return this;
        }
        public Integer getAgeBaseTimeType() {
            return this.ageBaseTimeType;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleCrowdLimitRules setAgeCalculateType(Integer ageCalculateType) {
            this.ageCalculateType = ageCalculateType;
            return this;
        }
        public Integer getAgeCalculateType() {
            return this.ageCalculateType;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleCrowdLimitRules setAgeMax(Integer ageMax) {
            this.ageMax = ageMax;
            return this;
        }
        public Integer getAgeMax() {
            return this.ageMax;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleCrowdLimitRules setAgeMin(Integer ageMin) {
            this.ageMin = ageMin;
            return this;
        }
        public Integer getAgeMin() {
            return this.ageMin;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleCrowdLimitRules setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleCrowdQuantityLimits extends TeaModel {
        /**
         * <p>The crowd name.</p>
         * 
         * <strong>example:</strong>
         * <p>Adult ticket</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The quantity limits for crowds.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("Quantity")
        public Integer quantity;

        public static TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleCrowdQuantityLimits build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleCrowdQuantityLimits self = new TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleCrowdQuantityLimits();
            return TeaModel.build(map, self);
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleCrowdQuantityLimits setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleCrowdQuantityLimits setQuantity(Integer quantity) {
            this.quantity = quantity;
            return this;
        }
        public Integer getQuantity() {
            return this.quantity;
        }

    }

    public static class TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleTravelerFieldRule extends TeaModel {
        /**
         * <p>Specifies whether the traveler date of birth is required.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Birthday")
        public Boolean birthday;

        /**
         * <p>Specifies whether the ID document is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Certificate")
        public Boolean certificate;

        /**
         * <p>The supported ID document types. Valid values: 1: ID card, 2: passport, 3: student ID, 4: military ID, 5: Home Return Permit, 6: Mainland Travel Permit for Taiwan Residents, 7: Exit-Entry Permit for Travelling to and from Hong Kong and Macao, 8: International Seafarer Certificate, 9: Foreign Permanent Resident ID Card, 10: police officer ID, 11: soldier ID, 12: Exit-Entry Permit for Travelling to Taiwan, 13: Exit-Entry Permit for Taiwan, 14: household register, 15: birth certificate, 16: driver&quot;s license, 17: Residence Permit for Hong Kong and Macao Residents, 18: Residence Permit for Taiwan Residents, 1000: other.</p>
         * 
         * <strong>example:</strong>
         * <p>[1, 2]</p>
         */
        @NameInMap("CertificateTypes")
        public java.util.List<Integer> certificateTypes;

        /**
         * <p>Specifies whether the international dialing code is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("DialingCode")
        public Boolean dialingCode;

        /**
         * <p>Specifies whether the traveler email address is required.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Email")
        public Boolean email;

        /**
         * <p>Specifies whether the traveler first name in English is required.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("FirstName")
        public Boolean firstName;

        /**
         * <p>Specifies whether gender is required.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Gender")
        public Boolean gender;

        /**
         * <p>Specifies whether the traveler last name in English is required.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("LastName")
        public Boolean lastName;

        /**
         * <p>Specifies whether the traveler mobile number is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Mobile")
        public Boolean mobile;

        /**
         * <p>Specifies whether the traveler name is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Name")
        public Boolean name;

        /**
         * <p>Specifies whether nationality is required.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Nationality")
        public Boolean nationality;

        public static TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleTravelerFieldRule build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleTravelerFieldRule self = new TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleTravelerFieldRule();
            return TeaModel.build(map, self);
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleTravelerFieldRule setBirthday(Boolean birthday) {
            this.birthday = birthday;
            return this;
        }
        public Boolean getBirthday() {
            return this.birthday;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleTravelerFieldRule setCertificate(Boolean certificate) {
            this.certificate = certificate;
            return this;
        }
        public Boolean getCertificate() {
            return this.certificate;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleTravelerFieldRule setCertificateTypes(java.util.List<Integer> certificateTypes) {
            this.certificateTypes = certificateTypes;
            return this;
        }
        public java.util.List<Integer> getCertificateTypes() {
            return this.certificateTypes;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleTravelerFieldRule setDialingCode(Boolean dialingCode) {
            this.dialingCode = dialingCode;
            return this;
        }
        public Boolean getDialingCode() {
            return this.dialingCode;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleTravelerFieldRule setEmail(Boolean email) {
            this.email = email;
            return this;
        }
        public Boolean getEmail() {
            return this.email;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleTravelerFieldRule setFirstName(Boolean firstName) {
            this.firstName = firstName;
            return this;
        }
        public Boolean getFirstName() {
            return this.firstName;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleTravelerFieldRule setGender(Boolean gender) {
            this.gender = gender;
            return this;
        }
        public Boolean getGender() {
            return this.gender;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleTravelerFieldRule setLastName(Boolean lastName) {
            this.lastName = lastName;
            return this;
        }
        public Boolean getLastName() {
            return this.lastName;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleTravelerFieldRule setMobile(Boolean mobile) {
            this.mobile = mobile;
            return this;
        }
        public Boolean getMobile() {
            return this.mobile;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleTravelerFieldRule setName(Boolean name) {
            this.name = name;
            return this;
        }
        public Boolean getName() {
            return this.name;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleTravelerFieldRule setNationality(Boolean nationality) {
            this.nationality = nationality;
            return this;
        }
        public Boolean getNationality() {
            return this.nationality;
        }

    }

    public static class TicketQueryProductResponseBodyDataProductBuyRuleTravelerRule extends TeaModel {
        /**
         * <p>The crowd limit rules.</p>
         */
        @NameInMap("CrowdLimitRules")
        public java.util.List<TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleCrowdLimitRules> crowdLimitRules;

        /**
         * <p>The quantity limits for crowds.</p>
         */
        @NameInMap("CrowdQuantityLimits")
        public java.util.List<TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleCrowdQuantityLimits> crowdQuantityLimits;

        /**
         * <p>Specifies whether traveler information is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("NeedFillTraveler")
        public Boolean needFillTraveler;

        /**
         * <p>The traveler field rule.</p>
         */
        @NameInMap("TravelerFieldRule")
        public TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleTravelerFieldRule travelerFieldRule;

        /**
         * <p>The dimension for filling in traveler information. Valid values: 1: order dimension, 2: copy dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("TravelerFillDimension")
        public Integer travelerFillDimension;

        /**
         * <p>The number of travelers.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("TravelerQuantity")
        public Integer travelerQuantity;

        public static TicketQueryProductResponseBodyDataProductBuyRuleTravelerRule build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryProductResponseBodyDataProductBuyRuleTravelerRule self = new TicketQueryProductResponseBodyDataProductBuyRuleTravelerRule();
            return TeaModel.build(map, self);
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleTravelerRule setCrowdLimitRules(java.util.List<TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleCrowdLimitRules> crowdLimitRules) {
            this.crowdLimitRules = crowdLimitRules;
            return this;
        }
        public java.util.List<TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleCrowdLimitRules> getCrowdLimitRules() {
            return this.crowdLimitRules;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleTravelerRule setCrowdQuantityLimits(java.util.List<TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleCrowdQuantityLimits> crowdQuantityLimits) {
            this.crowdQuantityLimits = crowdQuantityLimits;
            return this;
        }
        public java.util.List<TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleCrowdQuantityLimits> getCrowdQuantityLimits() {
            return this.crowdQuantityLimits;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleTravelerRule setNeedFillTraveler(Boolean needFillTraveler) {
            this.needFillTraveler = needFillTraveler;
            return this;
        }
        public Boolean getNeedFillTraveler() {
            return this.needFillTraveler;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleTravelerRule setTravelerFieldRule(TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleTravelerFieldRule travelerFieldRule) {
            this.travelerFieldRule = travelerFieldRule;
            return this;
        }
        public TicketQueryProductResponseBodyDataProductBuyRuleTravelerRuleTravelerFieldRule getTravelerFieldRule() {
            return this.travelerFieldRule;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleTravelerRule setTravelerFillDimension(Integer travelerFillDimension) {
            this.travelerFillDimension = travelerFillDimension;
            return this;
        }
        public Integer getTravelerFillDimension() {
            return this.travelerFillDimension;
        }

        public TicketQueryProductResponseBodyDataProductBuyRuleTravelerRule setTravelerQuantity(Integer travelerQuantity) {
            this.travelerQuantity = travelerQuantity;
            return this;
        }
        public Integer getTravelerQuantity() {
            return this.travelerQuantity;
        }

    }

    public static class TicketQueryProductResponseBodyDataProductBuyRule extends TeaModel {
        /**
         * <p>The advance purchase time rule.</p>
         */
        @NameInMap("AheadBuyTimePointRule")
        public TicketQueryProductResponseBodyDataProductBuyRuleAheadBuyTimePointRule aheadBuyTimePointRule;

        /**
         * <p>The contact rule.</p>
         */
        @NameInMap("ContactRule")
        public TicketQueryProductResponseBodyDataProductBuyRuleContactRule contactRule;

        /**
         * <p>The cross-order purchase quantity limit rules.</p>
         */
        @NameInMap("CrossOrderBuyQuantityLimitRules")
        public java.util.List<TicketQueryProductResponseBodyDataProductBuyRuleCrossOrderBuyQuantityLimitRules> crossOrderBuyQuantityLimitRules;

        /**
         * <p>The per-order purchase quantity limit rule.</p>
         */
        @NameInMap("PerOrderBuyQuantityLimitRule")
        public TicketQueryProductResponseBodyDataProductBuyRulePerOrderBuyQuantityLimitRule perOrderBuyQuantityLimitRule;

        /**
         * <p>The traveler rule.</p>
         */
        @NameInMap("TravelerRule")
        public TicketQueryProductResponseBodyDataProductBuyRuleTravelerRule travelerRule;

        public static TicketQueryProductResponseBodyDataProductBuyRule build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryProductResponseBodyDataProductBuyRule self = new TicketQueryProductResponseBodyDataProductBuyRule();
            return TeaModel.build(map, self);
        }

        public TicketQueryProductResponseBodyDataProductBuyRule setAheadBuyTimePointRule(TicketQueryProductResponseBodyDataProductBuyRuleAheadBuyTimePointRule aheadBuyTimePointRule) {
            this.aheadBuyTimePointRule = aheadBuyTimePointRule;
            return this;
        }
        public TicketQueryProductResponseBodyDataProductBuyRuleAheadBuyTimePointRule getAheadBuyTimePointRule() {
            return this.aheadBuyTimePointRule;
        }

        public TicketQueryProductResponseBodyDataProductBuyRule setContactRule(TicketQueryProductResponseBodyDataProductBuyRuleContactRule contactRule) {
            this.contactRule = contactRule;
            return this;
        }
        public TicketQueryProductResponseBodyDataProductBuyRuleContactRule getContactRule() {
            return this.contactRule;
        }

        public TicketQueryProductResponseBodyDataProductBuyRule setCrossOrderBuyQuantityLimitRules(java.util.List<TicketQueryProductResponseBodyDataProductBuyRuleCrossOrderBuyQuantityLimitRules> crossOrderBuyQuantityLimitRules) {
            this.crossOrderBuyQuantityLimitRules = crossOrderBuyQuantityLimitRules;
            return this;
        }
        public java.util.List<TicketQueryProductResponseBodyDataProductBuyRuleCrossOrderBuyQuantityLimitRules> getCrossOrderBuyQuantityLimitRules() {
            return this.crossOrderBuyQuantityLimitRules;
        }

        public TicketQueryProductResponseBodyDataProductBuyRule setPerOrderBuyQuantityLimitRule(TicketQueryProductResponseBodyDataProductBuyRulePerOrderBuyQuantityLimitRule perOrderBuyQuantityLimitRule) {
            this.perOrderBuyQuantityLimitRule = perOrderBuyQuantityLimitRule;
            return this;
        }
        public TicketQueryProductResponseBodyDataProductBuyRulePerOrderBuyQuantityLimitRule getPerOrderBuyQuantityLimitRule() {
            return this.perOrderBuyQuantityLimitRule;
        }

        public TicketQueryProductResponseBodyDataProductBuyRule setTravelerRule(TicketQueryProductResponseBodyDataProductBuyRuleTravelerRule travelerRule) {
            this.travelerRule = travelerRule;
            return this;
        }
        public TicketQueryProductResponseBodyDataProductBuyRuleTravelerRule getTravelerRule() {
            return this.travelerRule;
        }

    }

    public static class TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRulesFrom extends TeaModel {
        /**
         * <p>The anchor type. Valid values: 1: fixed time, 2: selected travel date, 3: ticketing time, 4: validity expiration date.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Anchor")
        public Integer anchor;

        /**
         * <p>The fixed time. This parameter is required when Anchor is set to 1. Format: yyyy-MM-dd.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-01</p>
         */
        @NameInMap("FixedTime")
        public String fixedTime;

        /**
         * <p>The time of day for the offset. Format: HH:MM.</p>
         * 
         * <strong>example:</strong>
         * <p>18:00</p>
         */
        @NameInMap("OffsetDayOfTime")
        public String offsetDayOfTime;

        /**
         * <p>The offset unit. An empty value indicates no offset. Valid values: 1: days, 2: hours, 3: minutes.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("OffsetUnit")
        public Integer offsetUnit;

        /**
         * <p>The offset value.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("OffsetValue")
        public Integer offsetValue;

        public static TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRulesFrom build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRulesFrom self = new TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRulesFrom();
            return TeaModel.build(map, self);
        }

        public TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRulesFrom setAnchor(Integer anchor) {
            this.anchor = anchor;
            return this;
        }
        public Integer getAnchor() {
            return this.anchor;
        }

        public TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRulesFrom setFixedTime(String fixedTime) {
            this.fixedTime = fixedTime;
            return this;
        }
        public String getFixedTime() {
            return this.fixedTime;
        }

        public TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRulesFrom setOffsetDayOfTime(String offsetDayOfTime) {
            this.offsetDayOfTime = offsetDayOfTime;
            return this;
        }
        public String getOffsetDayOfTime() {
            return this.offsetDayOfTime;
        }

        public TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRulesFrom setOffsetUnit(Integer offsetUnit) {
            this.offsetUnit = offsetUnit;
            return this;
        }
        public Integer getOffsetUnit() {
            return this.offsetUnit;
        }

        public TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRulesFrom setOffsetValue(Integer offsetValue) {
            this.offsetValue = offsetValue;
            return this;
        }
        public Integer getOffsetValue() {
            return this.offsetValue;
        }

    }

    public static class TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRulesTo extends TeaModel {
        /**
         * <p>The anchor type. Valid values: 1: fixed time, 2: selected travel date, 3: ticketing time, 4: validity expiration date.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Anchor")
        public Integer anchor;

        /**
         * <p>The fixed time. This parameter is required when Anchor is set to 1. Format: yyyy-MM-dd.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-01</p>
         */
        @NameInMap("FixedTime")
        public String fixedTime;

        /**
         * <p>The time of day for the offset. Format: HH:MM.</p>
         * 
         * <strong>example:</strong>
         * <p>18:00</p>
         */
        @NameInMap("OffsetDayOfTime")
        public String offsetDayOfTime;

        /**
         * <p>The offset unit. An empty value indicates no offset. Valid values: 1: days, 2: hours, 3: minutes.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("OffsetUnit")
        public Integer offsetUnit;

        /**
         * <p>The offset value.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("OffsetValue")
        public Integer offsetValue;

        public static TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRulesTo build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRulesTo self = new TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRulesTo();
            return TeaModel.build(map, self);
        }

        public TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRulesTo setAnchor(Integer anchor) {
            this.anchor = anchor;
            return this;
        }
        public Integer getAnchor() {
            return this.anchor;
        }

        public TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRulesTo setFixedTime(String fixedTime) {
            this.fixedTime = fixedTime;
            return this;
        }
        public String getFixedTime() {
            return this.fixedTime;
        }

        public TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRulesTo setOffsetDayOfTime(String offsetDayOfTime) {
            this.offsetDayOfTime = offsetDayOfTime;
            return this;
        }
        public String getOffsetDayOfTime() {
            return this.offsetDayOfTime;
        }

        public TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRulesTo setOffsetUnit(Integer offsetUnit) {
            this.offsetUnit = offsetUnit;
            return this;
        }
        public Integer getOffsetUnit() {
            return this.offsetUnit;
        }

        public TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRulesTo setOffsetValue(Integer offsetValue) {
            this.offsetValue = offsetValue;
            return this;
        }
        public Integer getOffsetValue() {
            return this.offsetValue;
        }

    }

    public static class TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRules extends TeaModel {
        /**
         * <p>The fee value. The semantics are determined by FeeType.</p>
         * 
         * <strong>example:</strong>
         * <p>0.2056</p>
         */
        @NameInMap("Fee")
        public Double fee;

        /**
         * <p>The fee base. Valid values: 1: Single ticket. 2: Order.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("FeeBase")
        public Integer feeBase;

        /**
         * <p>The refund fee type. Valid values: 1: Percentage. 2: Fixed amount.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("FeeType")
        public Integer feeType;

        /**
         * <p>The start time of the stage. A value of null indicates no limit.</p>
         */
        @NameInMap("From")
        public TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRulesFrom from;

        /**
         * <p>The end time of the stage. A value of null indicates no limit.</p>
         */
        @NameInMap("To")
        public TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRulesTo to;

        public static TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRules build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRules self = new TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRules();
            return TeaModel.build(map, self);
        }

        public TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRules setFee(Double fee) {
            this.fee = fee;
            return this;
        }
        public Double getFee() {
            return this.fee;
        }

        public TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRules setFeeBase(Integer feeBase) {
            this.feeBase = feeBase;
            return this;
        }
        public Integer getFeeBase() {
            return this.feeBase;
        }

        public TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRules setFeeType(Integer feeType) {
            this.feeType = feeType;
            return this;
        }
        public Integer getFeeType() {
            return this.feeType;
        }

        public TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRules setFrom(TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRulesFrom from) {
            this.from = from;
            return this;
        }
        public TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRulesFrom getFrom() {
            return this.from;
        }

        public TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRules setTo(TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRulesTo to) {
            this.to = to;
            return this;
        }
        public TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRulesTo getTo() {
            return this.to;
        }

    }

    public static class TicketQueryProductResponseBodyDataProductRefundRule extends TeaModel {
        /**
         * <p>The refund rules.</p>
         */
        @NameInMap("RefundStageRules")
        public java.util.List<TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRules> refundStageRules;

        /**
         * <p>The refund type. Valid values: 1: Refundable at any time. 2: Conditionally refundable. 3: Non-refundable.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("RefundType")
        public Integer refundType;

        public static TicketQueryProductResponseBodyDataProductRefundRule build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryProductResponseBodyDataProductRefundRule self = new TicketQueryProductResponseBodyDataProductRefundRule();
            return TeaModel.build(map, self);
        }

        public TicketQueryProductResponseBodyDataProductRefundRule setRefundStageRules(java.util.List<TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRules> refundStageRules) {
            this.refundStageRules = refundStageRules;
            return this;
        }
        public java.util.List<TicketQueryProductResponseBodyDataProductRefundRuleRefundStageRules> getRefundStageRules() {
            return this.refundStageRules;
        }

        public TicketQueryProductResponseBodyDataProductRefundRule setRefundType(Integer refundType) {
            this.refundType = refundType;
            return this;
        }
        public Integer getRefundType() {
            return this.refundType;
        }

    }

    public static class TicketQueryProductResponseBodyDataProductRegion extends TeaModel {
        /**
         * <p>The area name.</p>
         * 
         * <strong>example:</strong>
         * <p>Standard area</p>
         */
        @NameInMap("Name")
        public String name;

        public static TicketQueryProductResponseBodyDataProductRegion build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryProductResponseBodyDataProductRegion self = new TicketQueryProductResponseBodyDataProductRegion();
            return TeaModel.build(map, self);
        }

        public TicketQueryProductResponseBodyDataProductRegion setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class TicketQueryProductResponseBodyDataProductSellerAgent extends TeaModel {
        /**
         * <p>The store name.</p>
         * 
         * <strong>example:</strong>
         * <p>Fliggy Scenic Area and Theme Park Flagship Store</p>
         */
        @NameInMap("AgentName")
        public String agentName;

        /**
         * <p>The store type. Valid values: 1: Self-operated. 2: Official flagship. 3: Third-party. A value of null indicates empty.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AgentType")
        public Integer agentType;

        public static TicketQueryProductResponseBodyDataProductSellerAgent build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryProductResponseBodyDataProductSellerAgent self = new TicketQueryProductResponseBodyDataProductSellerAgent();
            return TeaModel.build(map, self);
        }

        public TicketQueryProductResponseBodyDataProductSellerAgent setAgentName(String agentName) {
            this.agentName = agentName;
            return this;
        }
        public String getAgentName() {
            return this.agentName;
        }

        public TicketQueryProductResponseBodyDataProductSellerAgent setAgentType(Integer agentType) {
            this.agentType = agentType;
            return this;
        }
        public Integer getAgentType() {
            return this.agentType;
        }

    }

    public static class TicketQueryProductResponseBodyDataProductSession extends TeaModel {
        /**
         * <p>The session end time.</p>
         * 
         * <strong>example:</strong>
         * <p>12:00</p>
         */
        @NameInMap("SessionEndTime")
        public String sessionEndTime;

        /**
         * <p>The session name.</p>
         * 
         * <strong>example:</strong>
         * <p>08:00-12:00</p>
         */
        @NameInMap("SessionName")
        public String sessionName;

        /**
         * <p>The session start time.</p>
         * 
         * <strong>example:</strong>
         * <p>08:00</p>
         */
        @NameInMap("SessionStartTime")
        public String sessionStartTime;

        public static TicketQueryProductResponseBodyDataProductSession build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryProductResponseBodyDataProductSession self = new TicketQueryProductResponseBodyDataProductSession();
            return TeaModel.build(map, self);
        }

        public TicketQueryProductResponseBodyDataProductSession setSessionEndTime(String sessionEndTime) {
            this.sessionEndTime = sessionEndTime;
            return this;
        }
        public String getSessionEndTime() {
            return this.sessionEndTime;
        }

        public TicketQueryProductResponseBodyDataProductSession setSessionName(String sessionName) {
            this.sessionName = sessionName;
            return this;
        }
        public String getSessionName() {
            return this.sessionName;
        }

        public TicketQueryProductResponseBodyDataProductSession setSessionStartTime(String sessionStartTime) {
            this.sessionStartTime = sessionStartTime;
            return this;
        }
        public String getSessionStartTime() {
            return this.sessionStartTime;
        }

    }

    public static class TicketQueryProductResponseBodyDataProductSpu extends TeaModel {
        /**
         * <p>The primary type name.</p>
         * 
         * <strong>example:</strong>
         * <p>Admission ticket</p>
         */
        @NameInMap("PrimaryTypeName")
        public String primaryTypeName;

        /**
         * <p>The reservation details.</p>
         * 
         * <strong>example:</strong>
         * <p>Ticket tier calendar details</p>
         */
        @NameInMap("ReserveDetail")
        public String reserveDetail;

        /**
         * <p>The reservation title.</p>
         * 
         * <strong>example:</strong>
         * <p>Ticket tier calendar description</p>
         */
        @NameInMap("ReserveTitle")
        public String reserveTitle;

        /**
         * <p>The secondary type name.</p>
         * 
         * <strong>example:</strong>
         * <p>Main admission ticket</p>
         */
        @NameInMap("SecondaryTypeName")
        public String secondaryTypeName;

        /**
         * <p>The charge item ID.</p>
         * 
         * <strong>example:</strong>
         * <p>3507</p>
         */
        @NameInMap("SpuId")
        public Long spuId;

        /**
         * <p>The charge item name.</p>
         * 
         * <strong>example:</strong>
         * <p>1-Day Ticket</p>
         */
        @NameInMap("SpuName")
        public String spuName;

        public static TicketQueryProductResponseBodyDataProductSpu build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryProductResponseBodyDataProductSpu self = new TicketQueryProductResponseBodyDataProductSpu();
            return TeaModel.build(map, self);
        }

        public TicketQueryProductResponseBodyDataProductSpu setPrimaryTypeName(String primaryTypeName) {
            this.primaryTypeName = primaryTypeName;
            return this;
        }
        public String getPrimaryTypeName() {
            return this.primaryTypeName;
        }

        public TicketQueryProductResponseBodyDataProductSpu setReserveDetail(String reserveDetail) {
            this.reserveDetail = reserveDetail;
            return this;
        }
        public String getReserveDetail() {
            return this.reserveDetail;
        }

        public TicketQueryProductResponseBodyDataProductSpu setReserveTitle(String reserveTitle) {
            this.reserveTitle = reserveTitle;
            return this;
        }
        public String getReserveTitle() {
            return this.reserveTitle;
        }

        public TicketQueryProductResponseBodyDataProductSpu setSecondaryTypeName(String secondaryTypeName) {
            this.secondaryTypeName = secondaryTypeName;
            return this;
        }
        public String getSecondaryTypeName() {
            return this.secondaryTypeName;
        }

        public TicketQueryProductResponseBodyDataProductSpu setSpuId(Long spuId) {
            this.spuId = spuId;
            return this;
        }
        public Long getSpuId() {
            return this.spuId;
        }

        public TicketQueryProductResponseBodyDataProductSpu setSpuName(String spuName) {
            this.spuName = spuName;
            return this;
        }
        public String getSpuName() {
            return this.spuName;
        }

    }

    public static class TicketQueryProductResponseBodyDataProductTicketKind extends TeaModel {
        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>Applicable to visitors aged 18 to 59, inclusive</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The ticket type ID.</p>
         * 
         * <strong>example:</strong>
         * <p>60484007</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The ticket type name.</p>
         * 
         * <strong>example:</strong>
         * <p>Adult ticket</p>
         */
        @NameInMap("Name")
        public String name;

        public static TicketQueryProductResponseBodyDataProductTicketKind build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryProductResponseBodyDataProductTicketKind self = new TicketQueryProductResponseBodyDataProductTicketKind();
            return TeaModel.build(map, self);
        }

        public TicketQueryProductResponseBodyDataProductTicketKind setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public TicketQueryProductResponseBodyDataProductTicketKind setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public TicketQueryProductResponseBodyDataProductTicketKind setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class TicketQueryProductResponseBodyDataProductUseRuleEffectTimePointRule extends TeaModel {
        /**
         * <p>The anchor type. Valid values: 1: fixed time, 2: selected travel date, 3: ticketing time, 4: validity expiration date.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Anchor")
        public Integer anchor;

        /**
         * <p>The fixed time. This parameter is required when Anchor is set to 1. Format: yyyy-MM-dd.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-01</p>
         */
        @NameInMap("FixedTime")
        public String fixedTime;

        /**
         * <p>The time of day for the offset. Format: HH:MM.</p>
         * 
         * <strong>example:</strong>
         * <p>18:00</p>
         */
        @NameInMap("OffsetDayOfTime")
        public String offsetDayOfTime;

        /**
         * <p>The offset unit. An empty value indicates no offset. Valid values: 1: days, 2: hours, 3: minutes.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("OffsetUnit")
        public Integer offsetUnit;

        /**
         * <p>The offset value.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("OffsetValue")
        public Integer offsetValue;

        public static TicketQueryProductResponseBodyDataProductUseRuleEffectTimePointRule build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryProductResponseBodyDataProductUseRuleEffectTimePointRule self = new TicketQueryProductResponseBodyDataProductUseRuleEffectTimePointRule();
            return TeaModel.build(map, self);
        }

        public TicketQueryProductResponseBodyDataProductUseRuleEffectTimePointRule setAnchor(Integer anchor) {
            this.anchor = anchor;
            return this;
        }
        public Integer getAnchor() {
            return this.anchor;
        }

        public TicketQueryProductResponseBodyDataProductUseRuleEffectTimePointRule setFixedTime(String fixedTime) {
            this.fixedTime = fixedTime;
            return this;
        }
        public String getFixedTime() {
            return this.fixedTime;
        }

        public TicketQueryProductResponseBodyDataProductUseRuleEffectTimePointRule setOffsetDayOfTime(String offsetDayOfTime) {
            this.offsetDayOfTime = offsetDayOfTime;
            return this;
        }
        public String getOffsetDayOfTime() {
            return this.offsetDayOfTime;
        }

        public TicketQueryProductResponseBodyDataProductUseRuleEffectTimePointRule setOffsetUnit(Integer offsetUnit) {
            this.offsetUnit = offsetUnit;
            return this;
        }
        public Integer getOffsetUnit() {
            return this.offsetUnit;
        }

        public TicketQueryProductResponseBodyDataProductUseRuleEffectTimePointRule setOffsetValue(Integer offsetValue) {
            this.offsetValue = offsetValue;
            return this;
        }
        public Integer getOffsetValue() {
            return this.offsetValue;
        }

    }

    public static class TicketQueryProductResponseBodyDataProductUseRuleEntryTimePeriods extends TeaModel {
        /**
         * <p>The start time.</p>
         * 
         * <strong>example:</strong>
         * <p>08:00</p>
         */
        @NameInMap("BeginTime")
        public String beginTime;

        /**
         * <p>The end time.</p>
         * 
         * <strong>example:</strong>
         * <p>17:00</p>
         */
        @NameInMap("EndTime")
        public String endTime;

        public static TicketQueryProductResponseBodyDataProductUseRuleEntryTimePeriods build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryProductResponseBodyDataProductUseRuleEntryTimePeriods self = new TicketQueryProductResponseBodyDataProductUseRuleEntryTimePeriods();
            return TeaModel.build(map, self);
        }

        public TicketQueryProductResponseBodyDataProductUseRuleEntryTimePeriods setBeginTime(String beginTime) {
            this.beginTime = beginTime;
            return this;
        }
        public String getBeginTime() {
            return this.beginTime;
        }

        public TicketQueryProductResponseBodyDataProductUseRuleEntryTimePeriods setEndTime(String endTime) {
            this.endTime = endTime;
            return this;
        }
        public String getEndTime() {
            return this.endTime;
        }

    }

    public static class TicketQueryProductResponseBodyDataProductUseRuleEntryWithVoucherRule extends TeaModel {
        /**
         * <p>The supplementary information for the voucher.</p>
         * 
         * <strong>example:</strong>
         * <p>Enter with a QR code</p>
         */
        @NameInMap("VoucherRemark")
        public String voucherRemark;

        /**
         * <p>The voucher types.</p>
         * 
         * <strong>example:</strong>
         * <p>[1]</p>
         */
        @NameInMap("VoucherTypes")
        public java.util.List<Integer> voucherTypes;

        public static TicketQueryProductResponseBodyDataProductUseRuleEntryWithVoucherRule build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryProductResponseBodyDataProductUseRuleEntryWithVoucherRule self = new TicketQueryProductResponseBodyDataProductUseRuleEntryWithVoucherRule();
            return TeaModel.build(map, self);
        }

        public TicketQueryProductResponseBodyDataProductUseRuleEntryWithVoucherRule setVoucherRemark(String voucherRemark) {
            this.voucherRemark = voucherRemark;
            return this;
        }
        public String getVoucherRemark() {
            return this.voucherRemark;
        }

        public TicketQueryProductResponseBodyDataProductUseRuleEntryWithVoucherRule setVoucherTypes(java.util.List<Integer> voucherTypes) {
            this.voucherTypes = voucherTypes;
            return this;
        }
        public java.util.List<Integer> getVoucherTypes() {
            return this.voucherTypes;
        }

    }

    public static class TicketQueryProductResponseBodyDataProductUseRulePickupsRule extends TeaModel {
        /**
         * <p>The list of ticket pickup addresses.</p>
         * 
         * <strong>example:</strong>
         * <p>Visitor center of the scenic area</p>
         */
        @NameInMap("PickupsAddress")
        public String pickupsAddress;

        /**
         * <p>The supplementary information for the voucher.</p>
         * 
         * <strong>example:</strong>
         * <p>Pick up tickets with an SMS message</p>
         */
        @NameInMap("VoucherRemark")
        public String voucherRemark;

        /**
         * <p>The voucher types.</p>
         * 
         * <strong>example:</strong>
         * <p>[1]</p>
         */
        @NameInMap("VoucherTypes")
        public java.util.List<Integer> voucherTypes;

        public static TicketQueryProductResponseBodyDataProductUseRulePickupsRule build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryProductResponseBodyDataProductUseRulePickupsRule self = new TicketQueryProductResponseBodyDataProductUseRulePickupsRule();
            return TeaModel.build(map, self);
        }

        public TicketQueryProductResponseBodyDataProductUseRulePickupsRule setPickupsAddress(String pickupsAddress) {
            this.pickupsAddress = pickupsAddress;
            return this;
        }
        public String getPickupsAddress() {
            return this.pickupsAddress;
        }

        public TicketQueryProductResponseBodyDataProductUseRulePickupsRule setVoucherRemark(String voucherRemark) {
            this.voucherRemark = voucherRemark;
            return this;
        }
        public String getVoucherRemark() {
            return this.voucherRemark;
        }

        public TicketQueryProductResponseBodyDataProductUseRulePickupsRule setVoucherTypes(java.util.List<Integer> voucherTypes) {
            this.voucherTypes = voucherTypes;
            return this;
        }
        public java.util.List<Integer> getVoucherTypes() {
            return this.voucherTypes;
        }

    }

    public static class TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRuleFrom extends TeaModel {
        /**
         * <p>The anchor type. Valid values: 1: fixed time, 2: selected travel date, 3: ticketing time, 4: validity expiration date.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Anchor")
        public Integer anchor;

        /**
         * <p>The fixed time. This parameter is required when Anchor is set to 1. Format: yyyy-MM-dd.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-01</p>
         */
        @NameInMap("FixedTime")
        public String fixedTime;

        /**
         * <p>The time of day for the offset. Format: HH:MM.</p>
         * 
         * <strong>example:</strong>
         * <p>18:00</p>
         */
        @NameInMap("OffsetDayOfTime")
        public String offsetDayOfTime;

        /**
         * <p>The offset unit. An empty value indicates no offset. Valid values: 1: days, 2: hours, 3: minutes.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("OffsetUnit")
        public Integer offsetUnit;

        /**
         * <p>The offset value.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("OffsetValue")
        public Integer offsetValue;

        public static TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRuleFrom build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRuleFrom self = new TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRuleFrom();
            return TeaModel.build(map, self);
        }

        public TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRuleFrom setAnchor(Integer anchor) {
            this.anchor = anchor;
            return this;
        }
        public Integer getAnchor() {
            return this.anchor;
        }

        public TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRuleFrom setFixedTime(String fixedTime) {
            this.fixedTime = fixedTime;
            return this;
        }
        public String getFixedTime() {
            return this.fixedTime;
        }

        public TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRuleFrom setOffsetDayOfTime(String offsetDayOfTime) {
            this.offsetDayOfTime = offsetDayOfTime;
            return this;
        }
        public String getOffsetDayOfTime() {
            return this.offsetDayOfTime;
        }

        public TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRuleFrom setOffsetUnit(Integer offsetUnit) {
            this.offsetUnit = offsetUnit;
            return this;
        }
        public Integer getOffsetUnit() {
            return this.offsetUnit;
        }

        public TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRuleFrom setOffsetValue(Integer offsetValue) {
            this.offsetValue = offsetValue;
            return this;
        }
        public Integer getOffsetValue() {
            return this.offsetValue;
        }

    }

    public static class TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRuleTo extends TeaModel {
        /**
         * <p>The anchor type. Valid values: 1: fixed time, 2: selected travel date, 3: ticketing time, 4: validity expiration date.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Anchor")
        public Integer anchor;

        /**
         * <p>The fixed time. This parameter is required when Anchor is set to 1. Format: yyyy-MM-dd.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-01</p>
         */
        @NameInMap("FixedTime")
        public String fixedTime;

        /**
         * <p>The time of day for the offset. Format: HH:MM.</p>
         * 
         * <strong>example:</strong>
         * <p>18:00</p>
         */
        @NameInMap("OffsetDayOfTime")
        public String offsetDayOfTime;

        /**
         * <p>The offset unit. An empty value indicates no offset. Valid values: 1: days, 2: hours, 3: minutes.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("OffsetUnit")
        public Integer offsetUnit;

        /**
         * <p>The offset value.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("OffsetValue")
        public Integer offsetValue;

        public static TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRuleTo build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRuleTo self = new TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRuleTo();
            return TeaModel.build(map, self);
        }

        public TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRuleTo setAnchor(Integer anchor) {
            this.anchor = anchor;
            return this;
        }
        public Integer getAnchor() {
            return this.anchor;
        }

        public TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRuleTo setFixedTime(String fixedTime) {
            this.fixedTime = fixedTime;
            return this;
        }
        public String getFixedTime() {
            return this.fixedTime;
        }

        public TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRuleTo setOffsetDayOfTime(String offsetDayOfTime) {
            this.offsetDayOfTime = offsetDayOfTime;
            return this;
        }
        public String getOffsetDayOfTime() {
            return this.offsetDayOfTime;
        }

        public TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRuleTo setOffsetUnit(Integer offsetUnit) {
            this.offsetUnit = offsetUnit;
            return this;
        }
        public Integer getOffsetUnit() {
            return this.offsetUnit;
        }

        public TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRuleTo setOffsetValue(Integer offsetValue) {
            this.offsetValue = offsetValue;
            return this;
        }
        public Integer getOffsetValue() {
            return this.offsetValue;
        }

    }

    public static class TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRule extends TeaModel {
        /**
         * <p>The available days of the week. Valid values: 1 to 7, where 1 represents Monday and 7 represents Sunday.</p>
         * 
         * <strong>example:</strong>
         * <p>[1, 2, 3, 4, 5, 6, 7]</p>
         */
        @NameInMap("AvailableWeeks")
        public java.util.List<Integer> availableWeeks;

        /**
         * <p>The start of the validity period. An empty value indicates negative infinity.</p>
         */
        @NameInMap("From")
        public TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRuleFrom from;

        /**
         * <p>The end of the validity period. An empty value indicates positive infinity.</p>
         */
        @NameInMap("To")
        public TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRuleTo to;

        /**
         * <p>The unavailable dates in the yyyy-MM-dd format.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;2026-01-01&quot;]</p>
         */
        @NameInMap("UnavailableDates")
        public java.util.List<String> unavailableDates;

        public static TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRule build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRule self = new TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRule();
            return TeaModel.build(map, self);
        }

        public TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRule setAvailableWeeks(java.util.List<Integer> availableWeeks) {
            this.availableWeeks = availableWeeks;
            return this;
        }
        public java.util.List<Integer> getAvailableWeeks() {
            return this.availableWeeks;
        }

        public TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRule setFrom(TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRuleFrom from) {
            this.from = from;
            return this;
        }
        public TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRuleFrom getFrom() {
            return this.from;
        }

        public TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRule setTo(TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRuleTo to) {
            this.to = to;
            return this;
        }
        public TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRuleTo getTo() {
            return this.to;
        }

        public TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRule setUnavailableDates(java.util.List<String> unavailableDates) {
            this.unavailableDates = unavailableDates;
            return this;
        }
        public java.util.List<String> getUnavailableDates() {
            return this.unavailableDates;
        }

    }

    public static class TicketQueryProductResponseBodyDataProductUseRule extends TeaModel {
        /**
         * <p>The effective period point rule.</p>
         */
        @NameInMap("EffectTimePointRule")
        public TicketQueryProductResponseBodyDataProductUseRuleEffectTimePointRule effectTimePointRule;

        /**
         * <p>The entry address.</p>
         * 
         * <strong>example:</strong>
         * <p>Main entrance of the scenic area</p>
         */
        @NameInMap("EntryAddress")
        public String entryAddress;

        /**
         * <p>The entry instructions.</p>
         * 
         * <strong>example:</strong>
         * <p>Make a ticket collection reservation at the manual service station next to the Hong Kong Disneyland Resort ticket office 2 hours before entry. Service hours are from 10:00 AM to 8:30 PM</p>
         */
        @NameInMap("EntryRemark")
        public String entryRemark;

        /**
         * <p>The entry time periods.</p>
         */
        @NameInMap("EntryTimePeriods")
        public java.util.List<TicketQueryProductResponseBodyDataProductUseRuleEntryTimePeriods> entryTimePeriods;

        /**
         * <p>The entry method. Valid values: 1: Ticket pickup. 2: Voucher.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("EntryType")
        public Integer entryType;

        /**
         * <p>The entry rules for using a voucher.</p>
         */
        @NameInMap("EntryWithVoucherRule")
        public TicketQueryProductResponseBodyDataProductUseRuleEntryWithVoucherRule entryWithVoucherRule;

        /**
         * <p>Specifies whether group assembly is required for entry.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("NeedAssemble")
        public Boolean needAssemble;

        /**
         * <p>Specifies whether advance booking is required for entry.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("NeedPrebook")
        public Boolean needPrebook;

        /**
         * <p>The other precautions.</p>
         * 
         * <strong>example:</strong>
         * <p>Bring a valid identity document</p>
         */
        @NameInMap("OtherNote")
        public String otherNote;

        /**
         * <p>The ticket pickup rules.</p>
         */
        @NameInMap("PickupsRule")
        public TicketQueryProductResponseBodyDataProductUseRulePickupsRule pickupsRule;

        /**
         * <p>The validity period rules.</p>
         */
        @NameInMap("ValidityPeriodRule")
        public TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRule validityPeriodRule;

        public static TicketQueryProductResponseBodyDataProductUseRule build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryProductResponseBodyDataProductUseRule self = new TicketQueryProductResponseBodyDataProductUseRule();
            return TeaModel.build(map, self);
        }

        public TicketQueryProductResponseBodyDataProductUseRule setEffectTimePointRule(TicketQueryProductResponseBodyDataProductUseRuleEffectTimePointRule effectTimePointRule) {
            this.effectTimePointRule = effectTimePointRule;
            return this;
        }
        public TicketQueryProductResponseBodyDataProductUseRuleEffectTimePointRule getEffectTimePointRule() {
            return this.effectTimePointRule;
        }

        public TicketQueryProductResponseBodyDataProductUseRule setEntryAddress(String entryAddress) {
            this.entryAddress = entryAddress;
            return this;
        }
        public String getEntryAddress() {
            return this.entryAddress;
        }

        public TicketQueryProductResponseBodyDataProductUseRule setEntryRemark(String entryRemark) {
            this.entryRemark = entryRemark;
            return this;
        }
        public String getEntryRemark() {
            return this.entryRemark;
        }

        public TicketQueryProductResponseBodyDataProductUseRule setEntryTimePeriods(java.util.List<TicketQueryProductResponseBodyDataProductUseRuleEntryTimePeriods> entryTimePeriods) {
            this.entryTimePeriods = entryTimePeriods;
            return this;
        }
        public java.util.List<TicketQueryProductResponseBodyDataProductUseRuleEntryTimePeriods> getEntryTimePeriods() {
            return this.entryTimePeriods;
        }

        public TicketQueryProductResponseBodyDataProductUseRule setEntryType(Integer entryType) {
            this.entryType = entryType;
            return this;
        }
        public Integer getEntryType() {
            return this.entryType;
        }

        public TicketQueryProductResponseBodyDataProductUseRule setEntryWithVoucherRule(TicketQueryProductResponseBodyDataProductUseRuleEntryWithVoucherRule entryWithVoucherRule) {
            this.entryWithVoucherRule = entryWithVoucherRule;
            return this;
        }
        public TicketQueryProductResponseBodyDataProductUseRuleEntryWithVoucherRule getEntryWithVoucherRule() {
            return this.entryWithVoucherRule;
        }

        public TicketQueryProductResponseBodyDataProductUseRule setNeedAssemble(Boolean needAssemble) {
            this.needAssemble = needAssemble;
            return this;
        }
        public Boolean getNeedAssemble() {
            return this.needAssemble;
        }

        public TicketQueryProductResponseBodyDataProductUseRule setNeedPrebook(Boolean needPrebook) {
            this.needPrebook = needPrebook;
            return this;
        }
        public Boolean getNeedPrebook() {
            return this.needPrebook;
        }

        public TicketQueryProductResponseBodyDataProductUseRule setOtherNote(String otherNote) {
            this.otherNote = otherNote;
            return this;
        }
        public String getOtherNote() {
            return this.otherNote;
        }

        public TicketQueryProductResponseBodyDataProductUseRule setPickupsRule(TicketQueryProductResponseBodyDataProductUseRulePickupsRule pickupsRule) {
            this.pickupsRule = pickupsRule;
            return this;
        }
        public TicketQueryProductResponseBodyDataProductUseRulePickupsRule getPickupsRule() {
            return this.pickupsRule;
        }

        public TicketQueryProductResponseBodyDataProductUseRule setValidityPeriodRule(TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRule validityPeriodRule) {
            this.validityPeriodRule = validityPeriodRule;
            return this;
        }
        public TicketQueryProductResponseBodyDataProductUseRuleValidityPeriodRule getValidityPeriodRule() {
            return this.validityPeriodRule;
        }

    }

    public static class TicketQueryProductResponseBodyDataProduct extends TeaModel {
        /**
         * <p>The booking type. Valid values: 1: Validity period type. 2: Reservation type.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("BookingType")
        public Integer bookingType;

        /**
         * <p>The product purchase rules.</p>
         */
        @NameInMap("BuyRule")
        public TicketQueryProductResponseBodyDataProductBuyRule buyRule;

        /**
         * <p>The supplementary description of cost inclusions.</p>
         * 
         * <strong>example:</strong>
         * <p>Includes one main admission ticket for the scenic spot</p>
         */
        @NameInMap("CostIncludeRemark")
        public String costIncludeRemark;

        /**
         * <p>The ticket issuance guarantee period in minutes.</p>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        @NameInMap("DeliverGuaranteeMinutes")
        public Integer deliverGuaranteeMinutes;

        /**
         * <strong>example:</strong>
         * <p>西湖游船成人票，含茶点</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The product images.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;<a href="https://example.com/detail1.jpg%22%5D">https://example.com/detail1.jpg&quot;]</a></p>
         */
        @NameInMap("Images")
        public java.util.List<String> images;

        /**
         * <p>The invoice issuer type. Valid values: 1: Ali Travel. 2: Merchant.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("InvoiceIssuerType")
        public Integer invoiceIssuerType;

        /**
         * <p>The payment time limit in minutes.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("PaymentLimitMinutes")
        public Integer paymentLimitMinutes;

        /**
         * <p>The product ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("ProductId")
        public String productId;

        /**
         * <p>The product name.</p>
         * 
         * <strong>example:</strong>
         * <p>West Lake Cruise Adult Ticket</p>
         */
        @NameInMap("ProductName")
        public String productName;

        /**
         * <p>The product refund rules.</p>
         */
        @NameInMap("RefundRule")
        public TicketQueryProductResponseBodyDataProductRefundRule refundRule;

        /**
         * <p>The area.</p>
         */
        @NameInMap("Region")
        public TicketQueryProductResponseBodyDataProductRegion region;

        /**
         * <p>The scenic spot ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("ScenicId")
        public Long scenicId;

        /**
         * <p>The store information.</p>
         */
        @NameInMap("SellerAgent")
        public TicketQueryProductResponseBodyDataProductSellerAgent sellerAgent;

        /**
         * <p>The session.</p>
         */
        @NameInMap("Session")
        public TicketQueryProductResponseBodyDataProductSession session;

        /**
         * <p>The settlement price calculation method. Valid values: 1: Suggested retail price. 2: Distribution price.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("SettlePriceCalculateType")
        public Integer settlePriceCalculateType;

        /**
         * <p>The charge item.</p>
         */
        @NameInMap("Spu")
        public TicketQueryProductResponseBodyDataProductSpu spu;

        /**
         * <p>The ticket type.</p>
         */
        @NameInMap("TicketKind")
        public TicketQueryProductResponseBodyDataProductTicketKind ticketKind;

        /**
         * <p>The product usage rules.</p>
         */
        @NameInMap("UseRule")
        public TicketQueryProductResponseBodyDataProductUseRule useRule;

        public static TicketQueryProductResponseBodyDataProduct build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryProductResponseBodyDataProduct self = new TicketQueryProductResponseBodyDataProduct();
            return TeaModel.build(map, self);
        }

        public TicketQueryProductResponseBodyDataProduct setBookingType(Integer bookingType) {
            this.bookingType = bookingType;
            return this;
        }
        public Integer getBookingType() {
            return this.bookingType;
        }

        public TicketQueryProductResponseBodyDataProduct setBuyRule(TicketQueryProductResponseBodyDataProductBuyRule buyRule) {
            this.buyRule = buyRule;
            return this;
        }
        public TicketQueryProductResponseBodyDataProductBuyRule getBuyRule() {
            return this.buyRule;
        }

        public TicketQueryProductResponseBodyDataProduct setCostIncludeRemark(String costIncludeRemark) {
            this.costIncludeRemark = costIncludeRemark;
            return this;
        }
        public String getCostIncludeRemark() {
            return this.costIncludeRemark;
        }

        public TicketQueryProductResponseBodyDataProduct setDeliverGuaranteeMinutes(Integer deliverGuaranteeMinutes) {
            this.deliverGuaranteeMinutes = deliverGuaranteeMinutes;
            return this;
        }
        public Integer getDeliverGuaranteeMinutes() {
            return this.deliverGuaranteeMinutes;
        }

        public TicketQueryProductResponseBodyDataProduct setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public TicketQueryProductResponseBodyDataProduct setImages(java.util.List<String> images) {
            this.images = images;
            return this;
        }
        public java.util.List<String> getImages() {
            return this.images;
        }

        public TicketQueryProductResponseBodyDataProduct setInvoiceIssuerType(Integer invoiceIssuerType) {
            this.invoiceIssuerType = invoiceIssuerType;
            return this;
        }
        public Integer getInvoiceIssuerType() {
            return this.invoiceIssuerType;
        }

        public TicketQueryProductResponseBodyDataProduct setPaymentLimitMinutes(Integer paymentLimitMinutes) {
            this.paymentLimitMinutes = paymentLimitMinutes;
            return this;
        }
        public Integer getPaymentLimitMinutes() {
            return this.paymentLimitMinutes;
        }

        public TicketQueryProductResponseBodyDataProduct setProductId(String productId) {
            this.productId = productId;
            return this;
        }
        public String getProductId() {
            return this.productId;
        }

        public TicketQueryProductResponseBodyDataProduct setProductName(String productName) {
            this.productName = productName;
            return this;
        }
        public String getProductName() {
            return this.productName;
        }

        public TicketQueryProductResponseBodyDataProduct setRefundRule(TicketQueryProductResponseBodyDataProductRefundRule refundRule) {
            this.refundRule = refundRule;
            return this;
        }
        public TicketQueryProductResponseBodyDataProductRefundRule getRefundRule() {
            return this.refundRule;
        }

        public TicketQueryProductResponseBodyDataProduct setRegion(TicketQueryProductResponseBodyDataProductRegion region) {
            this.region = region;
            return this;
        }
        public TicketQueryProductResponseBodyDataProductRegion getRegion() {
            return this.region;
        }

        public TicketQueryProductResponseBodyDataProduct setScenicId(Long scenicId) {
            this.scenicId = scenicId;
            return this;
        }
        public Long getScenicId() {
            return this.scenicId;
        }

        public TicketQueryProductResponseBodyDataProduct setSellerAgent(TicketQueryProductResponseBodyDataProductSellerAgent sellerAgent) {
            this.sellerAgent = sellerAgent;
            return this;
        }
        public TicketQueryProductResponseBodyDataProductSellerAgent getSellerAgent() {
            return this.sellerAgent;
        }

        public TicketQueryProductResponseBodyDataProduct setSession(TicketQueryProductResponseBodyDataProductSession session) {
            this.session = session;
            return this;
        }
        public TicketQueryProductResponseBodyDataProductSession getSession() {
            return this.session;
        }

        public TicketQueryProductResponseBodyDataProduct setSettlePriceCalculateType(Integer settlePriceCalculateType) {
            this.settlePriceCalculateType = settlePriceCalculateType;
            return this;
        }
        public Integer getSettlePriceCalculateType() {
            return this.settlePriceCalculateType;
        }

        public TicketQueryProductResponseBodyDataProduct setSpu(TicketQueryProductResponseBodyDataProductSpu spu) {
            this.spu = spu;
            return this;
        }
        public TicketQueryProductResponseBodyDataProductSpu getSpu() {
            return this.spu;
        }

        public TicketQueryProductResponseBodyDataProduct setTicketKind(TicketQueryProductResponseBodyDataProductTicketKind ticketKind) {
            this.ticketKind = ticketKind;
            return this;
        }
        public TicketQueryProductResponseBodyDataProductTicketKind getTicketKind() {
            return this.ticketKind;
        }

        public TicketQueryProductResponseBodyDataProduct setUseRule(TicketQueryProductResponseBodyDataProductUseRule useRule) {
            this.useRule = useRule;
            return this;
        }
        public TicketQueryProductResponseBodyDataProductUseRule getUseRule() {
            return this.useRule;
        }

    }

    public static class TicketQueryProductResponseBodyData extends TeaModel {
        /**
         * <p>The product.</p>
         */
        @NameInMap("Product")
        public TicketQueryProductResponseBodyDataProduct product;

        public static TicketQueryProductResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryProductResponseBodyData self = new TicketQueryProductResponseBodyData();
            return TeaModel.build(map, self);
        }

        public TicketQueryProductResponseBodyData setProduct(TicketQueryProductResponseBodyDataProduct product) {
            this.product = product;
            return this;
        }
        public TicketQueryProductResponseBodyDataProduct getProduct() {
            return this.product;
        }

    }

}
