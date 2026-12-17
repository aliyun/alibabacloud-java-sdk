// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mts20140618.models;

import com.aliyun.tea.*;

public class ImAuditResponseBody extends TeaModel {
    /**
     * <p>Indicates whether the queries per second (QPS) limit for image moderation is exceeded. Valid values:</p>
     * <ul>
     * <li>true: The limit is exceeded.</li>
     * <li>false: The limit is not exceeded.
     * The default QPS limit for image moderation is 5.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ImageQuotaExceed")
    public Boolean imageQuotaExceed;

    /**
     * <p>The image moderation results. If the call is successful (code=200), the results contain one or more elements. For more information about the parameters, see <a href="https://help.aliyun.com/document_detail/268644.html">Return data of the image and text moderation API</a>.</p>
     */
    @NameInMap("ImageResults")
    public ImAuditResponseBodyImageResults imageResults;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>5210DBB0-E327-4D45-ADBC-0B83C8793421</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the queries per second (QPS) limit for text moderation is exceeded. Valid values:</p>
     * <ul>
     * <li>true: The limit is exceeded.</li>
     * <li>false: The limit is not exceeded.
     * The default QPS limit for text moderation is 5.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("TextQuotaExceed")
    public Boolean textQuotaExceed;

    /**
     * <p>The text moderation results. If the call is successful (code=200), the results contain one or more elements. For more information about the parameters, see <a href="https://help.aliyun.com/document_detail/268644.html">Return data of the image and text moderation API</a>.</p>
     */
    @NameInMap("TextResults")
    public ImAuditResponseBodyTextResults textResults;

    public static ImAuditResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ImAuditResponseBody self = new ImAuditResponseBody();
        return TeaModel.build(map, self);
    }

    public ImAuditResponseBody setImageQuotaExceed(Boolean imageQuotaExceed) {
        this.imageQuotaExceed = imageQuotaExceed;
        return this;
    }
    public Boolean getImageQuotaExceed() {
        return this.imageQuotaExceed;
    }

    public ImAuditResponseBody setImageResults(ImAuditResponseBodyImageResults imageResults) {
        this.imageResults = imageResults;
        return this;
    }
    public ImAuditResponseBodyImageResults getImageResults() {
        return this.imageResults;
    }

    public ImAuditResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ImAuditResponseBody setTextQuotaExceed(Boolean textQuotaExceed) {
        this.textQuotaExceed = textQuotaExceed;
        return this;
    }
    public Boolean getTextQuotaExceed() {
        return this.textQuotaExceed;
    }

    public ImAuditResponseBody setTextResults(ImAuditResponseBodyTextResults textResults) {
        this.textResults = textResults;
        return this;
    }
    public ImAuditResponseBodyTextResults getTextResults() {
        return this.textResults;
    }

    public static class ImAuditResponseBodyImageResultsResultResultsFrames extends TeaModel {
        /**
         * <p>The confidence score. Valid values: 0 to 100. A higher confidence score indicates a higher credibility of the moderation result. Do not use this score in your business logic.</p>
         * 
         * <strong>example:</strong>
         * <p>89.85</p>
         */
        @NameInMap("rate")
        public Float rate;

        /**
         * <p>The temporary access URL of the truncated image. The URL is valid for 5 minutes.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://example.com/test-01.jpg">http://example.com/test-01.jpg</a></p>
         */
        @NameInMap("url")
        public String url;

        public static ImAuditResponseBodyImageResultsResultResultsFrames build(java.util.Map<String, ?> map) throws Exception {
            ImAuditResponseBodyImageResultsResultResultsFrames self = new ImAuditResponseBodyImageResultsResultResultsFrames();
            return TeaModel.build(map, self);
        }

        public ImAuditResponseBodyImageResultsResultResultsFrames setRate(Float rate) {
            this.rate = rate;
            return this;
        }
        public Float getRate() {
            return this.rate;
        }

        public ImAuditResponseBodyImageResultsResultResultsFrames setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

    }

    public static class ImAuditResponseBodyImageResultsResultResultsHintWordsInfo extends TeaModel {
        /**
         * <p>The content of the risk keyword hit by the text.</p>
         * 
         * <strong>example:</strong>
         * <p>Sensitive keyword</p>
         */
        @NameInMap("context")
        public String context;

        public static ImAuditResponseBodyImageResultsResultResultsHintWordsInfo build(java.util.Map<String, ?> map) throws Exception {
            ImAuditResponseBodyImageResultsResultResultsHintWordsInfo self = new ImAuditResponseBodyImageResultsResultResultsHintWordsInfo();
            return TeaModel.build(map, self);
        }

        public ImAuditResponseBodyImageResultsResultResultsHintWordsInfo setContext(String context) {
            this.context = context;
            return this;
        }
        public String getContext() {
            return this.context;
        }

    }

    public static class ImAuditResponseBodyImageResultsResultResultsLogoData extends TeaModel {
        /**
         * <p>The height of the logo area. Unit: pixels.</p>
         * 
         * <strong>example:</strong>
         * <p>106</p>
         */
        @NameInMap("h")
        public Float h;

        /**
         * <p>The name of the recognized logo.</p>
         * 
         * <strong>example:</strong>
         * <p>Hunan TV</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The type of the recognized logo. Valid values: TV (TV station logo).</p>
         * 
         * <strong>example:</strong>
         * <p>TV</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The width of the logo area. Unit: pixels.</p>
         * 
         * <strong>example:</strong>
         * <p>106</p>
         */
        @NameInMap("w")
        public Float w;

        /**
         * <p>The distance from the upper-left corner of the logo area to the y-axis, with the upper-left corner of the image as the coordinate origin. Unit: pixels.</p>
         * 
         * <strong>example:</strong>
         * <p>140</p>
         */
        @NameInMap("x")
        public Float x;

        /**
         * <p>The distance from the upper-left corner of the logo area to the x-axis, with the upper-left corner of the image as the coordinate origin. Unit: pixels.</p>
         * 
         * <strong>example:</strong>
         * <p>68</p>
         */
        @NameInMap("y")
        public Float y;

        public static ImAuditResponseBodyImageResultsResultResultsLogoData build(java.util.Map<String, ?> map) throws Exception {
            ImAuditResponseBodyImageResultsResultResultsLogoData self = new ImAuditResponseBodyImageResultsResultResultsLogoData();
            return TeaModel.build(map, self);
        }

        public ImAuditResponseBodyImageResultsResultResultsLogoData setH(Float h) {
            this.h = h;
            return this;
        }
        public Float getH() {
            return this.h;
        }

        public ImAuditResponseBodyImageResultsResultResultsLogoData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ImAuditResponseBodyImageResultsResultResultsLogoData setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public ImAuditResponseBodyImageResultsResultResultsLogoData setW(Float w) {
            this.w = w;
            return this;
        }
        public Float getW() {
            return this.w;
        }

        public ImAuditResponseBodyImageResultsResultResultsLogoData setX(Float x) {
            this.x = x;
            return this;
        }
        public Float getX() {
            return this.x;
        }

        public ImAuditResponseBodyImageResultsResultResultsLogoData setY(Float y) {
            this.y = y;
            return this;
        }
        public Float getY() {
            return this.y;
        }

    }

    public static class ImAuditResponseBodyImageResultsResultResultsProgramCodeData extends TeaModel {
        /**
         * <p>The height of the mini program code area. Unit: pixels.</p>
         * 
         * <strong>example:</strong>
         * <p>413.0</p>
         */
        @NameInMap("h")
        public Float h;

        /**
         * <p>The width of the mini program code area. Unit: pixels.</p>
         * 
         * <strong>example:</strong>
         * <p>402.0</p>
         */
        @NameInMap("w")
        public Float w;

        /**
         * <p>The distance from the upper-left corner of the mini program code area to the y-axis, with the upper-left corner of the image as the coordinate origin. Unit: pixels.</p>
         * 
         * <strong>example:</strong>
         * <p>11.0</p>
         */
        @NameInMap("x")
        public Float x;

        /**
         * <p>The distance from the upper-left corner of the mini program code area to the x-axis, with the upper-left corner of the image as the coordinate origin. Unit: pixels.</p>
         * 
         * <strong>example:</strong>
         * <p>0.0</p>
         */
        @NameInMap("y")
        public Float y;

        public static ImAuditResponseBodyImageResultsResultResultsProgramCodeData build(java.util.Map<String, ?> map) throws Exception {
            ImAuditResponseBodyImageResultsResultResultsProgramCodeData self = new ImAuditResponseBodyImageResultsResultResultsProgramCodeData();
            return TeaModel.build(map, self);
        }

        public ImAuditResponseBodyImageResultsResultResultsProgramCodeData setH(Float h) {
            this.h = h;
            return this;
        }
        public Float getH() {
            return this.h;
        }

        public ImAuditResponseBodyImageResultsResultResultsProgramCodeData setW(Float w) {
            this.w = w;
            return this;
        }
        public Float getW() {
            return this.w;
        }

        public ImAuditResponseBodyImageResultsResultResultsProgramCodeData setX(Float x) {
            this.x = x;
            return this;
        }
        public Float getX() {
            return this.x;
        }

        public ImAuditResponseBodyImageResultsResultResultsProgramCodeData setY(Float y) {
            this.y = y;
            return this;
        }
        public Float getY() {
            return this.y;
        }

    }

    public static class ImAuditResponseBodyImageResultsResultResultsQrcodeLocations extends TeaModel {
        /**
         * <p>The height of the QR code area. Unit: pixels.</p>
         * 
         * <strong>example:</strong>
         * <p>413.0</p>
         */
        @NameInMap("h")
        public Float h;

        /**
         * <p>The recognized QR code link.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://xxx">http://xxx</a></p>
         */
        @NameInMap("qrcode")
        public String qrcode;

        /**
         * <p>The width of the QR code area. Unit: pixels.</p>
         * 
         * <strong>example:</strong>
         * <p>402.0</p>
         */
        @NameInMap("w")
        public Float w;

        /**
         * <p>The distance from the upper-left corner of the QR code area to the y-axis, with the upper-left corner of the image as the coordinate origin. Unit: pixels.</p>
         * 
         * <strong>example:</strong>
         * <p>11</p>
         */
        @NameInMap("x")
        public Float x;

        /**
         * <p>The distance from the upper-left corner of the QR code area to the x-axis, with the upper-left corner of the image as the coordinate origin. Unit: pixels.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("y")
        public Float y;

        public static ImAuditResponseBodyImageResultsResultResultsQrcodeLocations build(java.util.Map<String, ?> map) throws Exception {
            ImAuditResponseBodyImageResultsResultResultsQrcodeLocations self = new ImAuditResponseBodyImageResultsResultResultsQrcodeLocations();
            return TeaModel.build(map, self);
        }

        public ImAuditResponseBodyImageResultsResultResultsQrcodeLocations setH(Float h) {
            this.h = h;
            return this;
        }
        public Float getH() {
            return this.h;
        }

        public ImAuditResponseBodyImageResultsResultResultsQrcodeLocations setQrcode(String qrcode) {
            this.qrcode = qrcode;
            return this;
        }
        public String getQrcode() {
            return this.qrcode;
        }

        public ImAuditResponseBodyImageResultsResultResultsQrcodeLocations setW(Float w) {
            this.w = w;
            return this;
        }
        public Float getW() {
            return this.w;
        }

        public ImAuditResponseBodyImageResultsResultResultsQrcodeLocations setX(Float x) {
            this.x = x;
            return this;
        }
        public Float getX() {
            return this.x;
        }

        public ImAuditResponseBodyImageResultsResultResultsQrcodeLocations setY(Float y) {
            this.y = y;
            return this;
        }
        public Float getY() {
            return this.y;
        }

    }

    public static class ImAuditResponseBodyImageResultsResultResultsSfaceDataFaces extends TeaModel {
        /**
         * <p>The face ID. The value is a string.</p>
         * 
         * <strong>example:</strong>
         * <p>AliFace_0001234</p>
         */
        @NameInMap("idid")
        public String idid;

        /**
         * <p>The name of the similar person. The value is a string.</p>
         * 
         * <strong>example:</strong>
         * <p>Matched person name</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The confidence score. The value is a floating-point number. Valid values: 0 to 100. A value of 0 indicates the lowest confidence, and a value of 100 indicates the highest confidence. A higher confidence score indicates a higher credibility of the person recognition result.</p>
         * 
         * <strong>example:</strong>
         * <p>91.54</p>
         */
        @NameInMap("re")
        public Float re;

        public static ImAuditResponseBodyImageResultsResultResultsSfaceDataFaces build(java.util.Map<String, ?> map) throws Exception {
            ImAuditResponseBodyImageResultsResultResultsSfaceDataFaces self = new ImAuditResponseBodyImageResultsResultResultsSfaceDataFaces();
            return TeaModel.build(map, self);
        }

        public ImAuditResponseBodyImageResultsResultResultsSfaceDataFaces setIdid(String idid) {
            this.idid = idid;
            return this;
        }
        public String getIdid() {
            return this.idid;
        }

        public ImAuditResponseBodyImageResultsResultResultsSfaceDataFaces setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ImAuditResponseBodyImageResultsResultResultsSfaceDataFaces setRe(Float re) {
            this.re = re;
            return this;
        }
        public Float getRe() {
            return this.re;
        }

    }

    public static class ImAuditResponseBodyImageResultsResultResultsSfaceData extends TeaModel {
        /**
         * <p>The recognized face information.</p>
         */
        @NameInMap("faces")
        public java.util.List<ImAuditResponseBodyImageResultsResultResultsSfaceDataFaces> faces;

        /**
         * <p>The height of the face area. Unit: pixels.</p>
         * 
         * <strong>example:</strong>
         * <p>121</p>
         */
        @NameInMap("h")
        public Float h;

        /**
         * <p>The width of the face area. Unit: pixels.</p>
         * 
         * <strong>example:</strong>
         * <p>47</p>
         */
        @NameInMap("w")
        public Float w;

        /**
         * <p>The distance from the upper-left corner of the face area to the y-axis, with the upper-left corner of the image as the coordinate origin. Unit: pixels.</p>
         * 
         * <strong>example:</strong>
         * <p>49</p>
         */
        @NameInMap("x")
        public Float x;

        /**
         * <p>The distance from the upper-left corner of the face area to the y-axis, with the upper-left corner of the image as the coordinate origin. Unit: pixels.</p>
         * 
         * <strong>example:</strong>
         * <p>39</p>
         */
        @NameInMap("y")
        public Float y;

        public static ImAuditResponseBodyImageResultsResultResultsSfaceData build(java.util.Map<String, ?> map) throws Exception {
            ImAuditResponseBodyImageResultsResultResultsSfaceData self = new ImAuditResponseBodyImageResultsResultResultsSfaceData();
            return TeaModel.build(map, self);
        }

        public ImAuditResponseBodyImageResultsResultResultsSfaceData setFaces(java.util.List<ImAuditResponseBodyImageResultsResultResultsSfaceDataFaces> faces) {
            this.faces = faces;
            return this;
        }
        public java.util.List<ImAuditResponseBodyImageResultsResultResultsSfaceDataFaces> getFaces() {
            return this.faces;
        }

        public ImAuditResponseBodyImageResultsResultResultsSfaceData setH(Float h) {
            this.h = h;
            return this;
        }
        public Float getH() {
            return this.h;
        }

        public ImAuditResponseBodyImageResultsResultResultsSfaceData setW(Float w) {
            this.w = w;
            return this;
        }
        public Float getW() {
            return this.w;
        }

        public ImAuditResponseBodyImageResultsResultResultsSfaceData setX(Float x) {
            this.x = x;
            return this;
        }
        public Float getX() {
            return this.x;
        }

        public ImAuditResponseBodyImageResultsResultResultsSfaceData setY(Float y) {
            this.y = y;
            return this;
        }
        public Float getY() {
            return this.y;
        }

    }

    public static class ImAuditResponseBodyImageResultsResultResults extends TeaModel {
        /**
         * <p>The category of the moderation result. The categories vary based on the moderation scenario. Details:</p>
         * <ul>
         * <li><p>Categories for the porn scenario:</p>
         * <ul>
         * <li><p>normal: normal.</p>
         * </li>
         * <li><p>sexy: sexy.</p>
         * </li>
         * <li><p>porn: pornographic.</p>
         * </li>
         * </ul>
         * </li>
         * <li><p>Categories for the terrorism scenario:</p>
         * <ul>
         * <li><p>normal: normal.</p>
         * </li>
         * <li><p>bloody: bloody.</p>
         * </li>
         * <li><p>explosion: explosion and smoke.</p>
         * </li>
         * <li><p>outfit: special outfit.</p>
         * </li>
         * <li><p>logo: special logo.</p>
         * </li>
         * <li><p>weapon: weapon.</p>
         * </li>
         * <li><p>politics: political content.</p>
         * </li>
         * <li><p>violence: violence.</p>
         * </li>
         * <li><p>crowd: crowd.</p>
         * </li>
         * <li><p>parade: parade.</p>
         * </li>
         * <li><p>carcrash: car crash.</p>
         * </li>
         * <li><p>flag: flag.</p>
         * </li>
         * <li><p>location: landmark.</p>
         * </li>
         * <li><p>others: others.</p>
         * </li>
         * </ul>
         * </li>
         * <li><p>Categories for the ad scenario:</p>
         * <ul>
         * <li><p>normal: normal.</p>
         * </li>
         * <li><p>ad: other ads.</p>
         * </li>
         * <li><p>politics: political content in text.</p>
         * </li>
         * <li><p>porn: pornographic content in text.</p>
         * </li>
         * <li><p>abuse: abusive content in text.</p>
         * </li>
         * <li><p>terrorism: terrorist content in text.</p>
         * </li>
         * <li><p>contraband: contraband content in text.</p>
         * </li>
         * <li><p>spam: other spam content in text.</p>
         * </li>
         * <li><p>npx: nuisance ad.</p>
         * </li>
         * <li><p>qrcode: QR code.</p>
         * </li>
         * <li><p>programCode: mini program code.</p>
         * </li>
         * </ul>
         * </li>
         * <li><p>Categories for the qrcode scenario:</p>
         * <ul>
         * <li><p>normal: normal.</p>
         * </li>
         * <li><p>qrcode: QR code.</p>
         * </li>
         * <li><p>programCode: mini program code.</p>
         * </li>
         * </ul>
         * </li>
         * <li><p>Categories for the live scenario:</p>
         * <ul>
         * <li><p>normal: normal.</p>
         * </li>
         * <li><p>meaningless: no content in the image, such as a black or white screen.</p>
         * </li>
         * <li><p>PIP: picture-in-picture.</p>
         * </li>
         * <li><p>smoking: smoking.</p>
         * </li>
         * <li><p>drivelive: in-car live streaming.</p>
         * </li>
         * </ul>
         * </li>
         * <li><p>Categories for the logo scenario:</p>
         * <ul>
         * <li><p>normal: normal.</p>
         * </li>
         * <li><p>TV: controlled logo.</p>
         * </li>
         * <li><p>trademark: trademark.</p>
         * </li>
         * </ul>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>sexy</p>
         */
        @NameInMap("Label")
        public String label;

        /**
         * <p>The confidence level. Valid values: 0 to 100. A value of 0 indicates the lowest confidence level, and a value of 100 indicates the highest confidence level. If suggestion is pass, a higher confidence level indicates a higher probability that the content is normal. If suggestion is review or block, a lower confidence level indicates a higher probability of a content violation.</p>
         * <blockquote>
         * <p>This value is for reference only. Do not use this value in your business logic. Use the suggestion and label (or sublabel returned by some operations) results to determine content violations.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>91.54</p>
         */
        @NameInMap("Rate")
        public Double rate;

        /**
         * <p>The image moderation scenario. Valid values:</p>
         * <ul>
         * <li><p>porn: intelligent pornography detection for images.</p>
         * </li>
         * <li><p>terrorism: terrorist and political content detection for images.</p>
         * </li>
         * <li><p>ad: ad and text violation detection.</p>
         * </li>
         * <li><p>qrcode: QR code detection for images.</p>
         * </li>
         * <li><p>live: undesirable scene detection for images.</p>
         * </li>
         * <li><p>logo: logo detection for images.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>porn</p>
         */
        @NameInMap("Scene")
        public String scene;

        /**
         * <p>The recommended operation to execute. Valid values for what to do next:</p>
         * <ul>
         * <li><p>pass: The content is normal, and no further operation is required.</p>
         * </li>
         * <li><p>review: The result is uncertain, and manual review is required.</p>
         * </li>
         * <li><p>block: The content violates regulations. Delete the content or restrict its public access.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>block</p>
         */
        @NameInMap("Suggestion")
        public String suggestion;

        /**
         * <p>The temporary access URLs of each frame image after truncation. This parameter is returned if the image to be moderated is truncated because it is too long.</p>
         */
        @NameInMap("frames")
        public java.util.List<ImAuditResponseBodyImageResultsResultResultsFrames> frames;

        /**
         * <p>The information about the risk keywords hit by the ad text in the image. This parameter is returned when the image contains ads or text violations.</p>
         */
        @NameInMap("hintWordsInfo")
        public java.util.List<ImAuditResponseBodyImageResultsResultResultsHintWordsInfo> hintWordsInfo;

        /**
         * <p>The recognized logo information. This parameter is returned when the image contains a logo.</p>
         */
        @NameInMap("logoData")
        public java.util.List<ImAuditResponseBodyImageResultsResultResultsLogoData> logoData;

        /**
         * <p>ocrData</p>
         */
        @NameInMap("ocrData")
        public java.util.List<String> ocrData;

        /**
         * <p>The location information of the mini program code. This parameter is returned when the image contains a mini program code.</p>
         */
        @NameInMap("programCodeData")
        public java.util.List<ImAuditResponseBodyImageResultsResultResultsProgramCodeData> programCodeData;

        /**
         * <p>The text information contained in all QR codes in the image. This parameter is returned when the image contains QR codes.</p>
         */
        @NameInMap("qrcodeData")
        public java.util.List<String> qrcodeData;

        /**
         * <p>The coordinate information of the QR codes recognized in the image.</p>
         */
        @NameInMap("qrcodeLocations")
        public java.util.List<ImAuditResponseBodyImageResultsResultResultsQrcodeLocations> qrcodeLocations;

        /**
         * <p>The recognized terrorist and political content information. This parameter is returned when the image contains terrorist or political content.</p>
         */
        @NameInMap("sfaceData")
        public java.util.List<ImAuditResponseBodyImageResultsResultResultsSfaceData> sfaceData;

        public static ImAuditResponseBodyImageResultsResultResults build(java.util.Map<String, ?> map) throws Exception {
            ImAuditResponseBodyImageResultsResultResults self = new ImAuditResponseBodyImageResultsResultResults();
            return TeaModel.build(map, self);
        }

        public ImAuditResponseBodyImageResultsResultResults setLabel(String label) {
            this.label = label;
            return this;
        }
        public String getLabel() {
            return this.label;
        }

        public ImAuditResponseBodyImageResultsResultResults setRate(Double rate) {
            this.rate = rate;
            return this;
        }
        public Double getRate() {
            return this.rate;
        }

        public ImAuditResponseBodyImageResultsResultResults setScene(String scene) {
            this.scene = scene;
            return this;
        }
        public String getScene() {
            return this.scene;
        }

        public ImAuditResponseBodyImageResultsResultResults setSuggestion(String suggestion) {
            this.suggestion = suggestion;
            return this;
        }
        public String getSuggestion() {
            return this.suggestion;
        }

        public ImAuditResponseBodyImageResultsResultResults setFrames(java.util.List<ImAuditResponseBodyImageResultsResultResultsFrames> frames) {
            this.frames = frames;
            return this;
        }
        public java.util.List<ImAuditResponseBodyImageResultsResultResultsFrames> getFrames() {
            return this.frames;
        }

        public ImAuditResponseBodyImageResultsResultResults setHintWordsInfo(java.util.List<ImAuditResponseBodyImageResultsResultResultsHintWordsInfo> hintWordsInfo) {
            this.hintWordsInfo = hintWordsInfo;
            return this;
        }
        public java.util.List<ImAuditResponseBodyImageResultsResultResultsHintWordsInfo> getHintWordsInfo() {
            return this.hintWordsInfo;
        }

        public ImAuditResponseBodyImageResultsResultResults setLogoData(java.util.List<ImAuditResponseBodyImageResultsResultResultsLogoData> logoData) {
            this.logoData = logoData;
            return this;
        }
        public java.util.List<ImAuditResponseBodyImageResultsResultResultsLogoData> getLogoData() {
            return this.logoData;
        }

        public ImAuditResponseBodyImageResultsResultResults setOcrData(java.util.List<String> ocrData) {
            this.ocrData = ocrData;
            return this;
        }
        public java.util.List<String> getOcrData() {
            return this.ocrData;
        }

        public ImAuditResponseBodyImageResultsResultResults setProgramCodeData(java.util.List<ImAuditResponseBodyImageResultsResultResultsProgramCodeData> programCodeData) {
            this.programCodeData = programCodeData;
            return this;
        }
        public java.util.List<ImAuditResponseBodyImageResultsResultResultsProgramCodeData> getProgramCodeData() {
            return this.programCodeData;
        }

        public ImAuditResponseBodyImageResultsResultResults setQrcodeData(java.util.List<String> qrcodeData) {
            this.qrcodeData = qrcodeData;
            return this;
        }
        public java.util.List<String> getQrcodeData() {
            return this.qrcodeData;
        }

        public ImAuditResponseBodyImageResultsResultResults setQrcodeLocations(java.util.List<ImAuditResponseBodyImageResultsResultResultsQrcodeLocations> qrcodeLocations) {
            this.qrcodeLocations = qrcodeLocations;
            return this;
        }
        public java.util.List<ImAuditResponseBodyImageResultsResultResultsQrcodeLocations> getQrcodeLocations() {
            return this.qrcodeLocations;
        }

        public ImAuditResponseBodyImageResultsResultResults setSfaceData(java.util.List<ImAuditResponseBodyImageResultsResultResultsSfaceData> sfaceData) {
            this.sfaceData = sfaceData;
            return this;
        }
        public java.util.List<ImAuditResponseBodyImageResultsResultResultsSfaceData> getSfaceData() {
            return this.sfaceData;
        }

    }

    public static class ImAuditResponseBodyImageResultsResult extends TeaModel {
        /**
         * <p>The error code, which is the same as the HTTP status code. This parameter is not returned if the operation is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        @NameInMap("code")
        public Long code;

        /**
         * <p>The data ID of the moderated object.</p>
         * <blockquote>
         * <p>If dataId is specified in the request parameters, the corresponding dataId is returned.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>uuid-1234-1234-1234</p>
         */
        @NameInMap("dataId")
        public String dataId;

        /**
         * <p>The additional information. In the ad scenario, this parameter may return the following content:
         * hitLibInfo: the information about the custom text library that is hit by the text in the image. The value is an array. For more information about the structure, see <a href="https://help.aliyun.com/document_detail/268644.html">hitLibInfo</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;hitLibInfo&quot;:[{&quot;context&quot;:&quot;Test video&quot;,&quot;libCode&quot;:&quot;1234567&quot;,&quot;libName&quot;:&quot;Similar text library a&quot;}]}</p>
         */
        @NameInMap("extras")
        public java.util.Map<String, ?> extras;

        /**
         * <p>The response message of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>ok</p>
         */
        @NameInMap("msg")
        public String msg;

        /**
         * <p>The returned results. If the call is successful, the results contain one or more elements. Each element is a struct.</p>
         */
        @NameInMap("results")
        public java.util.List<ImAuditResponseBodyImageResultsResultResults> results;

        /**
         * <p>The ID of the moderation task.</p>
         * 
         * <strong>example:</strong>
         * <p>img4wlJcb7p4wH4lAP3111111-12****</p>
         */
        @NameInMap("taskId")
        public String taskId;

        /**
         * <p>The URL of the moderated object.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://example.com/example-****.jpg">http://example.com/example-****.jpg</a></p>
         */
        @NameInMap("url")
        public String url;

        public static ImAuditResponseBodyImageResultsResult build(java.util.Map<String, ?> map) throws Exception {
            ImAuditResponseBodyImageResultsResult self = new ImAuditResponseBodyImageResultsResult();
            return TeaModel.build(map, self);
        }

        public ImAuditResponseBodyImageResultsResult setCode(Long code) {
            this.code = code;
            return this;
        }
        public Long getCode() {
            return this.code;
        }

        public ImAuditResponseBodyImageResultsResult setDataId(String dataId) {
            this.dataId = dataId;
            return this;
        }
        public String getDataId() {
            return this.dataId;
        }

        public ImAuditResponseBodyImageResultsResult setExtras(java.util.Map<String, ?> extras) {
            this.extras = extras;
            return this;
        }
        public java.util.Map<String, ?> getExtras() {
            return this.extras;
        }

        public ImAuditResponseBodyImageResultsResult setMsg(String msg) {
            this.msg = msg;
            return this;
        }
        public String getMsg() {
            return this.msg;
        }

        public ImAuditResponseBodyImageResultsResult setResults(java.util.List<ImAuditResponseBodyImageResultsResultResults> results) {
            this.results = results;
            return this;
        }
        public java.util.List<ImAuditResponseBodyImageResultsResultResults> getResults() {
            return this.results;
        }

        public ImAuditResponseBodyImageResultsResult setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public ImAuditResponseBodyImageResultsResult setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

    }

    public static class ImAuditResponseBodyImageResults extends TeaModel {
        /**
         * <p>The image moderation results.</p>
         */
        @NameInMap("result")
        public java.util.List<ImAuditResponseBodyImageResultsResult> result;

        public static ImAuditResponseBodyImageResults build(java.util.Map<String, ?> map) throws Exception {
            ImAuditResponseBodyImageResults self = new ImAuditResponseBodyImageResults();
            return TeaModel.build(map, self);
        }

        public ImAuditResponseBodyImageResults setResult(java.util.List<ImAuditResponseBodyImageResultsResult> result) {
            this.result = result;
            return this;
        }
        public java.util.List<ImAuditResponseBodyImageResultsResult> getResult() {
            return this.result;
        }

    }

    public static class ImAuditResponseBodyTextResultsResultResultsDetailsContexts extends TeaModel {
        /**
         * <p>The risk keyword hit by the moderated text. This parameter is returned if a keyword is hit. If an algorithm model is hit, this parameter is not returned.</p>
         * 
         * <strong>example:</strong>
         * <p>Door-to-door service</p>
         */
        @NameInMap("context")
        public String context;

        /**
         * <p>The code of the custom text library. This parameter is returned only when your custom text library is hit. The value is the text library code returned by the system after the risk text library is created.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("libCode")
        public String libCode;

        /**
         * <p>The name of the custom text library. This parameter is returned only when a custom text library is hit. The value is the name specified when the text library is created.</p>
         * 
         * <strong>example:</strong>
         * <p>Your custom dictionary name.</p>
         */
        @NameInMap("libName")
        public String libName;

        /**
         * <p>The position of the keyword in the original text. This parameter is returned if a keyword is hit.</p>
         */
        @NameInMap("positions")
        public java.util.List<String> positions;

        /**
         * <p>The type of the behavior rule. This parameter is returned only when a behavior rule is hit. Valid values:</p>
         * <ul>
         * <li>user_id</li>
         * <li>ip</li>
         * <li>umid</li>
         * <li>content</li>
         * <li>similar_content</li>
         * <li>imei</li>
         * <li>imsi</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ip</p>
         */
        @NameInMap("ruleType")
        public String ruleType;

        public static ImAuditResponseBodyTextResultsResultResultsDetailsContexts build(java.util.Map<String, ?> map) throws Exception {
            ImAuditResponseBodyTextResultsResultResultsDetailsContexts self = new ImAuditResponseBodyTextResultsResultResultsDetailsContexts();
            return TeaModel.build(map, self);
        }

        public ImAuditResponseBodyTextResultsResultResultsDetailsContexts setContext(String context) {
            this.context = context;
            return this;
        }
        public String getContext() {
            return this.context;
        }

        public ImAuditResponseBodyTextResultsResultResultsDetailsContexts setLibCode(String libCode) {
            this.libCode = libCode;
            return this;
        }
        public String getLibCode() {
            return this.libCode;
        }

        public ImAuditResponseBodyTextResultsResultResultsDetailsContexts setLibName(String libName) {
            this.libName = libName;
            return this;
        }
        public String getLibName() {
            return this.libName;
        }

        public ImAuditResponseBodyTextResultsResultResultsDetailsContexts setPositions(java.util.List<String> positions) {
            this.positions = positions;
            return this;
        }
        public java.util.List<String> getPositions() {
            return this.positions;
        }

        public ImAuditResponseBodyTextResultsResultResultsDetailsContexts setRuleType(String ruleType) {
            this.ruleType = ruleType;
            return this;
        }
        public String getRuleType() {
            return this.ruleType;
        }

    }

    public static class ImAuditResponseBodyTextResultsResultResultsDetails extends TeaModel {
        /**
         * <p>The category of the risk hit by the text. Valid values:</p>
         * <ul>
         * <li><p>spam: spam.</p>
         * </li>
         * <li><p>ad: ad.</p>
         * </li>
         * <li><p>politics: political content.</p>
         * </li>
         * <li><p>terrorism: terrorist content.</p>
         * </li>
         * <li><p>abuse: abusive content.</p>
         * </li>
         * <li><p>porn: pornographic content.</p>
         * </li>
         * <li><p>flood: flood.</p>
         * </li>
         * <li><p>contraband: contraband.</p>
         * </li>
         * <li><p>meaningless: meaningless content.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>porn</p>
         */
        @NameInMap("Label")
        public String label;

        /**
         * <p>The context information of the hit risk.</p>
         */
        @NameInMap("contexts")
        public java.util.List<ImAuditResponseBodyTextResultsResultResultsDetailsContexts> contexts;

        public static ImAuditResponseBodyTextResultsResultResultsDetails build(java.util.Map<String, ?> map) throws Exception {
            ImAuditResponseBodyTextResultsResultResultsDetails self = new ImAuditResponseBodyTextResultsResultResultsDetails();
            return TeaModel.build(map, self);
        }

        public ImAuditResponseBodyTextResultsResultResultsDetails setLabel(String label) {
            this.label = label;
            return this;
        }
        public String getLabel() {
            return this.label;
        }

        public ImAuditResponseBodyTextResultsResultResultsDetails setContexts(java.util.List<ImAuditResponseBodyTextResultsResultResultsDetailsContexts> contexts) {
            this.contexts = contexts;
            return this;
        }
        public java.util.List<ImAuditResponseBodyTextResultsResultResultsDetailsContexts> getContexts() {
            return this.contexts;
        }

    }

    public static class ImAuditResponseBodyTextResultsResultResults extends TeaModel {
        /**
         * <p>The hit risk information. A single piece of text may hit multiple risk details.</p>
         */
        @NameInMap("details")
        public java.util.List<ImAuditResponseBodyTextResultsResultResultsDetails> details;

        /**
         * <p>The category of the text spam detection result. Valid values:</p>
         * <ul>
         * <li><p>normal: Normal text.</p>
         * </li>
         * <li><p>spam: Spam.</p>
         * </li>
         * <li><p>ad: Advertising.</p>
         * </li>
         * <li><p>politics: Political content.</p>
         * </li>
         * <li><p>terrorism: Terrorism.</p>
         * </li>
         * <li><p>abuse: Abuse.</p>
         * </li>
         * <li><p>porn: Pornography.</p>
         * </li>
         * <li><p>flood: Flooding.</p>
         * </li>
         * <li><p>contraband: Contraband.</p>
         * </li>
         * <li><p>meaningless: Meaningless content.</p>
         * </li>
         * <li><p>customized: Custom (for example, matched a custom keyword).</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>porn</p>
         */
        @NameInMap("label")
        public String label;

        /**
         * <p>The confidence level score. Valid values: 0 (lowest confidence level) to 100 (highest confidence level). If suggestion is pass, a higher confidence level indicates a higher probability that the content is normal. If suggestion is review or block, a lower confidence level indicates a higher probability of a content violation.</p>
         * <blockquote>
         * <p>This value is for reference only. We strongly recommend that you do not use it in your business. Refer to the suggestion and label (or sublabel returned by some operations) results to determine whether there is a content violation.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>99.90</p>
         */
        @NameInMap("rate")
        public Double rate;

        /**
         * <p>The detection scenario.</p>
         * 
         * <strong>example:</strong>
         * <p>antispam</p>
         */
        @NameInMap("scene")
        public String scene;

        /**
         * <p>The recommended What to do next to execute. Valid values:</p>
         * <ul>
         * <li><p>pass: The text is normal and can be directly allowed.</p>
         * </li>
         * <li><p>review: The text requires further manual review.</p>
         * </li>
         * <li><p>block: The text is non-compliant and can be directly deleted or restricted from public access.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>block</p>
         */
        @NameInMap("suggestion")
        public String suggestion;

        public static ImAuditResponseBodyTextResultsResultResults build(java.util.Map<String, ?> map) throws Exception {
            ImAuditResponseBodyTextResultsResultResults self = new ImAuditResponseBodyTextResultsResultResults();
            return TeaModel.build(map, self);
        }

        public ImAuditResponseBodyTextResultsResultResults setDetails(java.util.List<ImAuditResponseBodyTextResultsResultResultsDetails> details) {
            this.details = details;
            return this;
        }
        public java.util.List<ImAuditResponseBodyTextResultsResultResultsDetails> getDetails() {
            return this.details;
        }

        public ImAuditResponseBodyTextResultsResultResults setLabel(String label) {
            this.label = label;
            return this;
        }
        public String getLabel() {
            return this.label;
        }

        public ImAuditResponseBodyTextResultsResultResults setRate(Double rate) {
            this.rate = rate;
            return this;
        }
        public Double getRate() {
            return this.rate;
        }

        public ImAuditResponseBodyTextResultsResultResults setScene(String scene) {
            this.scene = scene;
            return this;
        }
        public String getScene() {
            return this.scene;
        }

        public ImAuditResponseBodyTextResultsResultResults setSuggestion(String suggestion) {
            this.suggestion = suggestion;
            return this;
        }
        public String getSuggestion() {
            return this.suggestion;
        }

    }

    public static class ImAuditResponseBodyTextResultsResult extends TeaModel {
        /**
         * <p>The error code, which is the same as the HTTP status code. For more information, see <a href="https://help.aliyun.com/document_detail/29254.html">Error codes</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        @NameInMap("code")
        public Long code;

        /**
         * <p>The moderated text, which corresponds to the text to be moderated in the request.</p>
         * 
         * <strong>example:</strong>
         * <p>This is a test text.</p>
         */
        @NameInMap("content")
        public String content;

        /**
         * <p>The sequence number of the text.</p>
         * 
         * <strong>example:</strong>
         * <p>cfd33235-71a4-468b-8137-a5ffe323****</p>
         */
        @NameInMap("dataId")
        public String dataId;

        /**
         * <p>The response message of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        @NameInMap("msg")
        public String msg;

        /**
         * <p>The returned results. If the call is successful (code=200), the results contain one or more elements. Each element is a struct.</p>
         */
        @NameInMap("results")
        public java.util.List<ImAuditResponseBodyTextResultsResultResults> results;

        /**
         * <p>The ID of the moderation task.</p>
         * 
         * <strong>example:</strong>
         * <p>txt6HB8NQoEbU@5fosnj2xVEM-1t****</p>
         */
        @NameInMap("taskId")
        public String taskId;

        public static ImAuditResponseBodyTextResultsResult build(java.util.Map<String, ?> map) throws Exception {
            ImAuditResponseBodyTextResultsResult self = new ImAuditResponseBodyTextResultsResult();
            return TeaModel.build(map, self);
        }

        public ImAuditResponseBodyTextResultsResult setCode(Long code) {
            this.code = code;
            return this;
        }
        public Long getCode() {
            return this.code;
        }

        public ImAuditResponseBodyTextResultsResult setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public ImAuditResponseBodyTextResultsResult setDataId(String dataId) {
            this.dataId = dataId;
            return this;
        }
        public String getDataId() {
            return this.dataId;
        }

        public ImAuditResponseBodyTextResultsResult setMsg(String msg) {
            this.msg = msg;
            return this;
        }
        public String getMsg() {
            return this.msg;
        }

        public ImAuditResponseBodyTextResultsResult setResults(java.util.List<ImAuditResponseBodyTextResultsResultResults> results) {
            this.results = results;
            return this;
        }
        public java.util.List<ImAuditResponseBodyTextResultsResultResults> getResults() {
            return this.results;
        }

        public ImAuditResponseBodyTextResultsResult setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

    }

    public static class ImAuditResponseBodyTextResults extends TeaModel {
        /**
         * <p>The text moderation results.</p>
         */
        @NameInMap("result")
        public java.util.List<ImAuditResponseBodyTextResultsResult> result;

        public static ImAuditResponseBodyTextResults build(java.util.Map<String, ?> map) throws Exception {
            ImAuditResponseBodyTextResults self = new ImAuditResponseBodyTextResults();
            return TeaModel.build(map, self);
        }

        public ImAuditResponseBodyTextResults setResult(java.util.List<ImAuditResponseBodyTextResultsResult> result) {
            this.result = result;
            return this;
        }
        public java.util.List<ImAuditResponseBodyTextResultsResult> getResult() {
            return this.result;
        }

    }

}
