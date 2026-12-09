// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TicketQueryScenicResponseBody extends TeaModel {
    /**
     * <p>The response data.</p>
     */
    @NameInMap("Data")
    public TicketQueryScenicResponseBodyData data;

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

    public static TicketQueryScenicResponseBody build(java.util.Map<String, ?> map) throws Exception {
        TicketQueryScenicResponseBody self = new TicketQueryScenicResponseBody();
        return TeaModel.build(map, self);
    }

    public TicketQueryScenicResponseBody setData(TicketQueryScenicResponseBodyData data) {
        this.data = data;
        return this;
    }
    public TicketQueryScenicResponseBodyData getData() {
        return this.data;
    }

    public TicketQueryScenicResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public TicketQueryScenicResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public TicketQueryScenicResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public TicketQueryScenicResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class TicketQueryScenicResponseBodyDataScenic extends TeaModel {
        /**
         * <p>The address of the scenic spot.</p>
         * 
         * <strong>example:</strong>
         * <p>No. 1 Longjing Road, Xihu District, Hangzhou</p>
         */
        @NameInMap("Address")
        public String address;

        /**
         * <p>The city where the scenic spot is located.</p>
         * 
         * <strong>example:</strong>
         * <p>Hangzhou</p>
         */
        @NameInMap("City")
        public String city;

        /**
         * <p>The country where the scenic spot is located.</p>
         * 
         * <strong>example:</strong>
         * <p>China</p>
         */
        @NameInMap("Country")
        public String country;

        /**
         * <p>The description of the scenic spot.</p>
         * 
         * <strong>example:</strong>
         * <p>National 5A-level tourist attraction</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The list of image URLs for the scenic spot.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;<a href="https://example.com/img1.jpg%22%5D">https://example.com/img1.jpg&quot;]</a></p>
         */
        @NameInMap("Images")
        public java.util.List<String> images;

        /**
         * <p>The latitude. The number of decimal places is consistent with the upstream system.</p>
         * 
         * <strong>example:</strong>
         * <p>31.138026</p>
         */
        @NameInMap("Latitude")
        public Double latitude;

        /**
         * <p>The level of the scenic spot.</p>
         * 
         * <strong>example:</strong>
         * <p>AAAAA</p>
         */
        @NameInMap("Level")
        public String level;

        /**
         * <p>The longitude. The number of decimal places is consistent with the upstream system.</p>
         * 
         * <strong>example:</strong>
         * <p>121.658793</p>
         */
        @NameInMap("Longitude")
        public Double longitude;

        /**
         * <p>The name of the scenic spot.</p>
         * 
         * <strong>example:</strong>
         * <p>West Lake Scenic Area</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The opening hours of the scenic spot. The format is not fixed.</p>
         * 
         * <strong>example:</strong>
         * <p>08:00-17:30</p>
         */
        @NameInMap("OpeningTime")
        public String openingTime;

        /**
         * <p>The contact phone number of the scenic spot.</p>
         * 
         * <strong>example:</strong>
         * <p>0571-12345678</p>
         */
        @NameInMap("Phone")
        public String phone;

        /**
         * <p>The preferential policies. The value is a JSON string.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;type&quot;:&quot;Children&quot;,&quot;typeDesc&quot;:&quot;Discounted tickets are available for children aged 3 (inclusive) to 11 (inclusive)&quot;},{&quot;type&quot;:&quot;Seniors&quot;,&quot;typeDesc&quot;:&quot;Discounted tickets are available for seniors aged 65 (inclusive) and above&quot;}]</p>
         */
        @NameInMap("PreferentialPolicy")
        public String preferentialPolicy;

        /**
         * <p>The province where the scenic spot is located.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhejiang</p>
         */
        @NameInMap("Province")
        public String province;

        /**
         * <p>The recommended visit duration.</p>
         * 
         * <strong>example:</strong>
         * <p>1 day</p>
         */
        @NameInMap("ResidenceTime")
        public String residenceTime;

        /**
         * <p>The ID of the scenic spot.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("ScenicId")
        public Long scenicId;

        /**
         * <p>The time zone where the scenic spot is located.</p>
         * 
         * <strong>example:</strong>
         * <p>Asia/Shanghai</p>
         */
        @NameInMap("Timezone")
        public String timezone;

        public static TicketQueryScenicResponseBodyDataScenic build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryScenicResponseBodyDataScenic self = new TicketQueryScenicResponseBodyDataScenic();
            return TeaModel.build(map, self);
        }

        public TicketQueryScenicResponseBodyDataScenic setAddress(String address) {
            this.address = address;
            return this;
        }
        public String getAddress() {
            return this.address;
        }

        public TicketQueryScenicResponseBodyDataScenic setCity(String city) {
            this.city = city;
            return this;
        }
        public String getCity() {
            return this.city;
        }

        public TicketQueryScenicResponseBodyDataScenic setCountry(String country) {
            this.country = country;
            return this;
        }
        public String getCountry() {
            return this.country;
        }

        public TicketQueryScenicResponseBodyDataScenic setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public TicketQueryScenicResponseBodyDataScenic setImages(java.util.List<String> images) {
            this.images = images;
            return this;
        }
        public java.util.List<String> getImages() {
            return this.images;
        }

        public TicketQueryScenicResponseBodyDataScenic setLatitude(Double latitude) {
            this.latitude = latitude;
            return this;
        }
        public Double getLatitude() {
            return this.latitude;
        }

        public TicketQueryScenicResponseBodyDataScenic setLevel(String level) {
            this.level = level;
            return this;
        }
        public String getLevel() {
            return this.level;
        }

        public TicketQueryScenicResponseBodyDataScenic setLongitude(Double longitude) {
            this.longitude = longitude;
            return this;
        }
        public Double getLongitude() {
            return this.longitude;
        }

        public TicketQueryScenicResponseBodyDataScenic setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public TicketQueryScenicResponseBodyDataScenic setOpeningTime(String openingTime) {
            this.openingTime = openingTime;
            return this;
        }
        public String getOpeningTime() {
            return this.openingTime;
        }

        public TicketQueryScenicResponseBodyDataScenic setPhone(String phone) {
            this.phone = phone;
            return this;
        }
        public String getPhone() {
            return this.phone;
        }

        public TicketQueryScenicResponseBodyDataScenic setPreferentialPolicy(String preferentialPolicy) {
            this.preferentialPolicy = preferentialPolicy;
            return this;
        }
        public String getPreferentialPolicy() {
            return this.preferentialPolicy;
        }

        public TicketQueryScenicResponseBodyDataScenic setProvince(String province) {
            this.province = province;
            return this;
        }
        public String getProvince() {
            return this.province;
        }

        public TicketQueryScenicResponseBodyDataScenic setResidenceTime(String residenceTime) {
            this.residenceTime = residenceTime;
            return this;
        }
        public String getResidenceTime() {
            return this.residenceTime;
        }

        public TicketQueryScenicResponseBodyDataScenic setScenicId(Long scenicId) {
            this.scenicId = scenicId;
            return this;
        }
        public Long getScenicId() {
            return this.scenicId;
        }

        public TicketQueryScenicResponseBodyDataScenic setTimezone(String timezone) {
            this.timezone = timezone;
            return this;
        }
        public String getTimezone() {
            return this.timezone;
        }

    }

    public static class TicketQueryScenicResponseBodyData extends TeaModel {
        /**
         * <p>The scenic spot information.</p>
         */
        @NameInMap("Scenic")
        public TicketQueryScenicResponseBodyDataScenic scenic;

        public static TicketQueryScenicResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            TicketQueryScenicResponseBodyData self = new TicketQueryScenicResponseBodyData();
            return TeaModel.build(map, self);
        }

        public TicketQueryScenicResponseBodyData setScenic(TicketQueryScenicResponseBodyDataScenic scenic) {
            this.scenic = scenic;
            return this;
        }
        public TicketQueryScenicResponseBodyDataScenic getScenic() {
            return this.scenic;
        }

    }

}
