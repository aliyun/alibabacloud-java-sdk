// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20180501.models;

import com.aliyun.tea.*;

public class SendRcsMessageRequest extends TeaModel {
    /**
     * <p>The RCS agent ID used to send the message. Specify the platform agent ID under the current account. The ID must be exactly 20 Unicode code points in length and cannot consist entirely of whitespace characters. Do not specify the ID assigned by the supplier.</p>
     * 
     * <strong>example:</strong>
     * <p>RCSAGENT000000000001</p>
     */
    @NameInMap("AgentId")
    public String agentId;

    /**
     * <p>The message content. You must specify the Type parameter and the corresponding content. If you use an SDK, pass the content object. If you construct an RPC request, serialize the content into a UTF-8 JSON string and encode it once according to the signature rules. The maximum size of the content after platform conversion is 250,000 bytes, which includes buttons, links, and escape characters, but excludes the media files themselves and the Extra parameter.</p>
     */
    @NameInMap("Content")
    public SendRcsMessageRequestContent content;

    /**
     * <p>The custom business string, such as an order ID or transaction ID, up to 256 Unicode code points. The downstream status receipt returns this value as-is in the root-level extra field. Do not use it to deduplicate send requests.</p>
     * 
     * <strong>example:</strong>
     * <p>APPT-001</p>
     */
    @NameInMap("Extra")
    public String extra;

    /**
     * <p>The international mobile phone number of the recipient. Specify the country or region code and the mobile phone number. The number must contain 2 to 15 digits, cannot start with 0, and can be prefixed with a plus sign (+). Do not include spaces, hyphens, parentheses, or the 00 prefix. Mobile phone numbers in the Chinese mainland (+86) are not supported.</p>
     * 
     * <strong>example:</strong>
     * <p>+12025550123</p>
     */
    @NameInMap("Recipient")
    public String recipient;

    public static SendRcsMessageRequest build(java.util.Map<String, ?> map) throws Exception {
        SendRcsMessageRequest self = new SendRcsMessageRequest();
        return TeaModel.build(map, self);
    }

    public SendRcsMessageRequest setAgentId(String agentId) {
        this.agentId = agentId;
        return this;
    }
    public String getAgentId() {
        return this.agentId;
    }

    public SendRcsMessageRequest setContent(SendRcsMessageRequestContent content) {
        this.content = content;
        return this;
    }
    public SendRcsMessageRequestContent getContent() {
        return this.content;
    }

    public SendRcsMessageRequest setExtra(String extra) {
        this.extra = extra;
        return this;
    }
    public String getExtra() {
        return this.extra;
    }

    public SendRcsMessageRequest setRecipient(String recipient) {
        this.recipient = recipient;
        return this;
    }
    public String getRecipient() {
        return this.recipient;
    }

    public static class SendRcsMessageRequestContentMediaContentInfo extends TeaModel {
        /**
         * <p>The public HTTPS URL of the media file. This parameter is required. The URL can contain up to 2,048 characters. Omit the port or use port 443 to ensure that the file can be downloaded without logon. Do not include user credentials, control characters, or URL fragments.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/media/appointment.jpg">https://example.com/media/appointment.jpg</a></p>
         */
        @NameInMap("FileUrl")
        public String fileUrl;

        /**
         * <p>The public HTTPS URL of the thumbnail. The URL can contain up to 2,048 characters. Omit the port or use port 443 to ensure that the file can be downloaded without logon. Do not include user credentials, control characters, or URL fragments.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/media/appointment-thumb.jpg">https://example.com/media/appointment-thumb.jpg</a></p>
         */
        @NameInMap("ThumbnailUrl")
        public String thumbnailUrl;

        public static SendRcsMessageRequestContentMediaContentInfo build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentMediaContentInfo self = new SendRcsMessageRequestContentMediaContentInfo();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentMediaContentInfo setFileUrl(String fileUrl) {
            this.fileUrl = fileUrl;
            return this;
        }
        public String getFileUrl() {
            return this.fileUrl;
        }

        public SendRcsMessageRequestContentMediaContentInfo setThumbnailUrl(String thumbnailUrl) {
            this.thumbnailUrl = thumbnailUrl;
            return this;
        }
        public String getThumbnailUrl() {
            return this.thumbnailUrl;
        }

    }

    public static class SendRcsMessageRequestContentMedia extends TeaModel {
        /**
         * <p>The media file information. Provide the URL of the original file. You can also provide the URL of the thumbnail.</p>
         */
        @NameInMap("ContentInfo")
        public SendRcsMessageRequestContentMediaContentInfo contentInfo;

        /**
         * <p>The media height applies only to media in cards. Omit this field when you send a standalone media message. Do not pass the card height example to this field.</p>
         * 
         * <strong>example:</strong>
         * <p>MEDIUM</p>
         */
        @NameInMap("Height")
        public String height;

        public static SendRcsMessageRequestContentMedia build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentMedia self = new SendRcsMessageRequestContentMedia();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentMedia setContentInfo(SendRcsMessageRequestContentMediaContentInfo contentInfo) {
            this.contentInfo = contentInfo;
            return this;
        }
        public SendRcsMessageRequestContentMediaContentInfo getContentInfo() {
            return this.contentInfo;
        }

        public SendRcsMessageRequestContentMedia setHeight(String height) {
            this.height = height;
            return this;
        }
        public String getHeight() {
            return this.height;
        }

    }

    public static class SendRcsMessageRequestContentRichCardCarouselCardCardContentsMediaContentInfo extends TeaModel {
        /**
         * <p>The public HTTPS URL of the media file. This parameter is required. The URL can contain up to 2,048 characters. Omit the port or use port 443 to ensure that the file can be downloaded without logon. Do not include user credentials, control characters, or URL fragments.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/media/appointment.jpg">https://example.com/media/appointment.jpg</a></p>
         */
        @NameInMap("FileUrl")
        public String fileUrl;

        /**
         * <p>The public HTTPS URL of the thumbnail. The URL can contain up to 2,048 characters. Omit the port or use port 443 to ensure that the file can be downloaded without logon. Do not include user credentials, control characters, or URL fragments.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/media/appointment-thumb.jpg">https://example.com/media/appointment-thumb.jpg</a></p>
         */
        @NameInMap("ThumbnailUrl")
        public String thumbnailUrl;

        public static SendRcsMessageRequestContentRichCardCarouselCardCardContentsMediaContentInfo build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentRichCardCarouselCardCardContentsMediaContentInfo self = new SendRcsMessageRequestContentRichCardCarouselCardCardContentsMediaContentInfo();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsMediaContentInfo setFileUrl(String fileUrl) {
            this.fileUrl = fileUrl;
            return this;
        }
        public String getFileUrl() {
            return this.fileUrl;
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsMediaContentInfo setThumbnailUrl(String thumbnailUrl) {
            this.thumbnailUrl = thumbnailUrl;
            return this;
        }
        public String getThumbnailUrl() {
            return this.thumbnailUrl;
        }

    }

    public static class SendRcsMessageRequestContentRichCardCarouselCardCardContentsMedia extends TeaModel {
        /**
         * <p>The media file information. Provide the URL of the original file. You can also provide the URL of the thumbnail.</p>
         */
        @NameInMap("ContentInfo")
        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsMediaContentInfo contentInfo;

        /**
         * <p>The height of the media in the card. This parameter is required when media is used. Valid values: SHORT, MEDIUM, and TALL. If CardWidth is set to SMALL, only SHORT and MEDIUM are supported.</p>
         * 
         * <strong>example:</strong>
         * <p>MEDIUM</p>
         */
        @NameInMap("Height")
        public String height;

        public static SendRcsMessageRequestContentRichCardCarouselCardCardContentsMedia build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentRichCardCarouselCardCardContentsMedia self = new SendRcsMessageRequestContentRichCardCarouselCardCardContentsMedia();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsMedia setContentInfo(SendRcsMessageRequestContentRichCardCarouselCardCardContentsMediaContentInfo contentInfo) {
            this.contentInfo = contentInfo;
            return this;
        }
        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsMediaContentInfo getContentInfo() {
            return this.contentInfo;
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsMedia setHeight(String height) {
            this.height = height;
            return this;
        }
        public String getHeight() {
            return this.height;
        }

    }

    public static class SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionCreateCalendarEventAction extends TeaModel {
        /**
         * <p>The supplementary description of the calendar event, such as notes for visiting the store. The description can contain up to 500 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Please arrive at the store 10 minutes in advance</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The end time of the event. Specify the number of milliseconds that have elapsed since 00:00:00 UTC on January 1, 1970. The end time must be later than the start time.</p>
         * 
         * <strong>example:</strong>
         * <p>1796094000000</p>
         */
        @NameInMap("EndTime")
        public Long endTime;

        /**
         * <p>The start time of the event. Specify the number of milliseconds that have elapsed since 00:00:00 UTC on January 1, 1970. Convert the time to a timestamp based on the time zone of the appointment location.</p>
         * 
         * <strong>example:</strong>
         * <p>1796090400000</p>
         */
        @NameInMap("StartTime")
        public Long startTime;

        /**
         * <p>The title of the calendar event, such as store appointment. This parameter is required when you create a calendar event. The title can contain up to 100 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Store appointment</p>
         */
        @NameInMap("Title")
        public String title;

        public static SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionCreateCalendarEventAction build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionCreateCalendarEventAction self = new SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionCreateCalendarEventAction();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionCreateCalendarEventAction setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionCreateCalendarEventAction setEndTime(Long endTime) {
            this.endTime = endTime;
            return this;
        }
        public Long getEndTime() {
            return this.endTime;
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionCreateCalendarEventAction setStartTime(Long startTime) {
            this.startTime = startTime;
            return this;
        }
        public Long getStartTime() {
            return this.startTime;
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionCreateCalendarEventAction setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

    public static class SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionDialAction extends TeaModel {
        /**
         * <p>The phone number used by the dial button. The number can contain only digits, plus signs (+), asterisks (*), and number signs (#). You can specify a short code supported by the service.</p>
         * 
         * <strong>example:</strong>
         * <p>+12025550124</p>
         */
        @NameInMap("PhoneNumber")
        public String phoneNumber;

        public static SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionDialAction build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionDialAction self = new SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionDialAction();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionDialAction setPhoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }
        public String getPhoneNumber() {
            return this.phoneNumber;
        }

    }

    public static class SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionOpenUrlAction extends TeaModel {
        /**
         * <p>The method used to open the link. BROWSER indicates that a browser is used. WEBVIEW indicates that an in-app web page is used. If you select WEBVIEW, you must also specify WebviewViewMode.</p>
         * 
         * <strong>example:</strong>
         * <p>WEBVIEW</p>
         */
        @NameInMap("Application")
        public String application;

        /**
         * <p>The description of the in-app web page. You can specify this parameter only when Application is set to WEBVIEW. The description can contain up to 2,048 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Appointment details</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The HTTP or HTTPS URL that is opened after the user clicks the button. The URL can contain up to 2,048 characters. Do not include user credentials or control characters.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/appointments/APPT-001">https://example.com/appointments/APPT-001</a></p>
         */
        @NameInMap("Url")
        public String url;

        /**
         * <p>The display mode of the in-app web page. This parameter is required when Application is set to WEBVIEW. Valid values: FULL (full screen), HALF (half screen), and TALL (tall screen). Omit this parameter if a browser is used.</p>
         * 
         * <strong>example:</strong>
         * <p>HALF</p>
         */
        @NameInMap("WebviewViewMode")
        public String webviewViewMode;

        public static SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionOpenUrlAction build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionOpenUrlAction self = new SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionOpenUrlAction();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionOpenUrlAction setApplication(String application) {
            this.application = application;
            return this;
        }
        public String getApplication() {
            return this.application;
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionOpenUrlAction setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionOpenUrlAction setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionOpenUrlAction setWebviewViewMode(String webviewViewMode) {
            this.webviewViewMode = webviewViewMode;
            return this;
        }
        public String getWebviewViewMode() {
            return this.webviewViewMode;
        }

    }

    public static class SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionViewLocationActionLatLong extends TeaModel {
        /**
         * <p>The latitude of the destination, in degrees. Valid values: -90 to 90. A positive value indicates north latitude, and a negative value indicates south latitude.</p>
         * 
         * <strong>example:</strong>
         * <p>1.2868</p>
         */
        @NameInMap("Latitude")
        public Double latitude;

        /**
         * <p>The longitude of the destination, in degrees. Valid values: -180 to 180. A positive value indicates east longitude, and a negative value indicates west longitude.</p>
         * 
         * <strong>example:</strong>
         * <p>103.8545</p>
         */
        @NameInMap("Longitude")
        public Double longitude;

        public static SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionViewLocationActionLatLong build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionViewLocationActionLatLong self = new SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionViewLocationActionLatLong();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionViewLocationActionLatLong setLatitude(Double latitude) {
            this.latitude = latitude;
            return this;
        }
        public Double getLatitude() {
            return this.latitude;
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionViewLocationActionLatLong setLongitude(Double longitude) {
            this.longitude = longitude;
            return this;
        }
        public Double getLongitude() {
            return this.longitude;
        }

    }

    public static class SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionViewLocationAction extends TeaModel {
        /**
         * <p>The name of the place displayed on the map marker, such as the store name. The label can contain up to 2,048 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample store</p>
         */
        @NameInMap("Label")
        public String label;

        /**
         * <p>The latitude and longitude of the destination. Specify both Latitude and Longitude. If you use coordinates, omit the Query parameter.</p>
         */
        @NameInMap("LatLong")
        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionViewLocationActionLatLong latLong;

        /**
         * <p>The map search keyword, such as a place name or a detailed address. The keyword can contain up to 2,048 characters. This parameter and the LatLong parameter are mutually exclusive.</p>
         * 
         * <strong>example:</strong>
         * <p>Marina Bay, Singapore</p>
         */
        @NameInMap("Query")
        public String query;

        public static SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionViewLocationAction build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionViewLocationAction self = new SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionViewLocationAction();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionViewLocationAction setLabel(String label) {
            this.label = label;
            return this;
        }
        public String getLabel() {
            return this.label;
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionViewLocationAction setLatLong(SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionViewLocationActionLatLong latLong) {
            this.latLong = latLong;
            return this;
        }
        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionViewLocationActionLatLong getLatLong() {
            return this.latLong;
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionViewLocationAction setQuery(String query) {
            this.query = query;
            return this;
        }
        public String getQuery() {
            return this.query;
        }

    }

    public static class SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsAction extends TeaModel {
        /**
         * <p>Invites the user to create a calendar event. Specify the event title, start time, and end time. You can also add a description.</p>
         */
        @NameInMap("CreateCalendarEventAction")
        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionCreateCalendarEventAction createCalendarEventAction;

        /**
         * <p>Opens the dialer interface. If you select this action, specify the target number in the PhoneNumber parameter.</p>
         */
        @NameInMap("DialAction")
        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionDialAction dialAction;

        /**
         * <p>The fallback HTTPS URL that is opened when the terminal cannot perform the specified action. The URL can contain up to 2,048 characters. Do not include user credentials or control characters.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/appointments/APPT-001">https://example.com/appointments/APPT-001</a></p>
         */
        @NameInMap("FallbackUrl")
        public String fallbackUrl;

        /**
         * <p>Opens the specified web page. Specify the Url parameter. You can use the Application parameter to specify how the URL is opened.</p>
         */
        @NameInMap("OpenUrlAction")
        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionOpenUrlAction openUrlAction;

        /**
         * <p>The business data returned when the user clicks the action button. Encode 1 to 1,536 bytes of data into a standard Base64 string. Retain the required equal signs at the end. The encoded string can contain up to 2,048 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>dmlldw==</p>
         */
        @NameInMap("PostbackData")
        public String postbackData;

        /**
         * <p>Invites the user to share the current location. If you select this action, pass an empty object {}. The user decides whether to share the location.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("ShareLocationAction")
        public java.util.Map<String, ?> shareLocationAction;

        /**
         * <p>The text displayed on the action button, such as view appointment. This parameter is required when you set an action. The text can contain up to 25 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>View appointment</p>
         */
        @NameInMap("Text")
        public String text;

        /**
         * <p>Opens a map to view the specified location. Specify the latitude and longitude by using LatLong, or search for a place by using Query. You can specify only one of them.</p>
         */
        @NameInMap("ViewLocationAction")
        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionViewLocationAction viewLocationAction;

        public static SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsAction build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsAction self = new SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsAction();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsAction setCreateCalendarEventAction(SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionCreateCalendarEventAction createCalendarEventAction) {
            this.createCalendarEventAction = createCalendarEventAction;
            return this;
        }
        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionCreateCalendarEventAction getCreateCalendarEventAction() {
            return this.createCalendarEventAction;
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsAction setDialAction(SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionDialAction dialAction) {
            this.dialAction = dialAction;
            return this;
        }
        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionDialAction getDialAction() {
            return this.dialAction;
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsAction setFallbackUrl(String fallbackUrl) {
            this.fallbackUrl = fallbackUrl;
            return this;
        }
        public String getFallbackUrl() {
            return this.fallbackUrl;
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsAction setOpenUrlAction(SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionOpenUrlAction openUrlAction) {
            this.openUrlAction = openUrlAction;
            return this;
        }
        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionOpenUrlAction getOpenUrlAction() {
            return this.openUrlAction;
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsAction setPostbackData(String postbackData) {
            this.postbackData = postbackData;
            return this;
        }
        public String getPostbackData() {
            return this.postbackData;
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsAction setShareLocationAction(java.util.Map<String, ?> shareLocationAction) {
            this.shareLocationAction = shareLocationAction;
            return this;
        }
        public java.util.Map<String, ?> getShareLocationAction() {
            return this.shareLocationAction;
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsAction setText(String text) {
            this.text = text;
            return this;
        }
        public String getText() {
            return this.text;
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsAction setViewLocationAction(SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionViewLocationAction viewLocationAction) {
            this.viewLocationAction = viewLocationAction;
            return this;
        }
        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionViewLocationAction getViewLocationAction() {
            return this.viewLocationAction;
        }

    }

    public static class SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsReply extends TeaModel {
        /**
         * <p>The business data returned when the user selects the suggested reply. Encode 1 to 1,536 bytes of data into a standard Base64 string. Retain the required equal signs at the end. The encoded string can contain up to 2,048 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Y29uZmlybQ==</p>
         */
        @NameInMap("PostbackData")
        public String postbackData;

        /**
         * <p>The display text of the suggested reply, such as confirm store visit. This parameter is required when you set a suggested reply. The text can contain up to 25 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Confirm store visit</p>
         */
        @NameInMap("Text")
        public String text;

        public static SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsReply build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsReply self = new SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsReply();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsReply setPostbackData(String postbackData) {
            this.postbackData = postbackData;
            return this;
        }
        public String getPostbackData() {
            return this.postbackData;
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsReply setText(String text) {
            this.text = text;
            return this;
        }
        public String getText() {
            return this.text;
        }

    }

    public static class SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestions extends TeaModel {
        /**
         * <p>The action button. This parameter and the Reply parameter are mutually exclusive. Specify the Text and PostbackData parameters, and then select an action from opening a URL, dialing a number, viewing a location, sharing a location, or creating a calendar event.</p>
         */
        @NameInMap("Action")
        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsAction action;

        /**
         * <p>The suggested reply. This parameter and the Action parameter are mutually exclusive. Specify the Text parameter for the reply text that the user can select, and the PostbackData parameter used to identify the option.</p>
         */
        @NameInMap("Reply")
        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsReply reply;

        /**
         * <p>Persistent display applies only to message-level suggestions for text messages. For in-card suggestions, omit this field and do not pass PERSISTENT.</p>
         * 
         * <strong>example:</strong>
         * <p>PERSISTENT</p>
         */
        @NameInMap("SuggestionDisplay")
        public String suggestionDisplay;

        public static SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestions build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestions self = new SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestions();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestions setAction(SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsAction action) {
            this.action = action;
            return this;
        }
        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsAction getAction() {
            return this.action;
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestions setReply(SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsReply reply) {
            this.reply = reply;
            return this;
        }
        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsReply getReply() {
            return this.reply;
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestions setSuggestionDisplay(String suggestionDisplay) {
            this.suggestionDisplay = suggestionDisplay;
            return this;
        }
        public String getSuggestionDisplay() {
            return this.suggestionDisplay;
        }

    }

    public static class SendRcsMessageRequestContentRichCardCarouselCardCardContents extends TeaModel {
        /**
         * <p>The descriptive text of the card, such as appointment notes. Maximum of 2,000 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Please arrive at the store 10 minutes in advance</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The image or video displayed in the card. When using media, specify both ContentInfo and Height.</p>
         */
        @NameInMap("Media")
        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsMedia media;

        /**
         * <p>The list of suggestions for the current card. Each card supports up to 4 suggestions, which are counted separately from message-level suggestions. For each item, select a suggested reply or an action button.</p>
         */
        @NameInMap("Suggestions")
        public java.util.List<SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestions> suggestions;

        /**
         * <p>The title of the card. Maximum of 200 characters. You must specify at least the title or media.</p>
         * 
         * <strong>example:</strong>
         * <p>Appointment reminder</p>
         */
        @NameInMap("Title")
        public String title;

        public static SendRcsMessageRequestContentRichCardCarouselCardCardContents build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentRichCardCarouselCardCardContents self = new SendRcsMessageRequestContentRichCardCarouselCardCardContents();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContents setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContents setMedia(SendRcsMessageRequestContentRichCardCarouselCardCardContentsMedia media) {
            this.media = media;
            return this;
        }
        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsMedia getMedia() {
            return this.media;
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContents setSuggestions(java.util.List<SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestions> suggestions) {
            this.suggestions = suggestions;
            return this;
        }
        public java.util.List<SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestions> getSuggestions() {
            return this.suggestions;
        }

        public SendRcsMessageRequestContentRichCardCarouselCardCardContents setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

    public static class SendRcsMessageRequestContentRichCardCarouselCard extends TeaModel {
        /**
         * <p>The list of cards arranged in display order, containing 2 to 10 cards. Each card must include at least a title or media.</p>
         */
        @NameInMap("CardContents")
        public java.util.List<SendRcsMessageRequestContentRichCardCarouselCardCardContents> cardContents;

        /**
         * <p>The width of all cards in the carousel. A value of SMALL indicates narrow cards, and MEDIUM indicates medium-width cards. For narrow cards, the media height cannot be set to TALL.</p>
         * 
         * <strong>example:</strong>
         * <p>MEDIUM</p>
         */
        @NameInMap("CardWidth")
        public String cardWidth;

        public static SendRcsMessageRequestContentRichCardCarouselCard build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentRichCardCarouselCard self = new SendRcsMessageRequestContentRichCardCarouselCard();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentRichCardCarouselCard setCardContents(java.util.List<SendRcsMessageRequestContentRichCardCarouselCardCardContents> cardContents) {
            this.cardContents = cardContents;
            return this;
        }
        public java.util.List<SendRcsMessageRequestContentRichCardCarouselCardCardContents> getCardContents() {
            return this.cardContents;
        }

        public SendRcsMessageRequestContentRichCardCarouselCard setCardWidth(String cardWidth) {
            this.cardWidth = cardWidth;
            return this;
        }
        public String getCardWidth() {
            return this.cardWidth;
        }

    }

    public static class SendRcsMessageRequestContentRichCardStandaloneCardCardContentMediaContentInfo extends TeaModel {
        /**
         * <p>The public HTTPS URL of the media file. This parameter is required. The URL can contain up to 2,048 characters. Omit the port or use port 443 to ensure that the file can be downloaded without logon. Do not include user credentials, control characters, or URL fragments.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/media/appointment.jpg">https://example.com/media/appointment.jpg</a></p>
         */
        @NameInMap("FileUrl")
        public String fileUrl;

        /**
         * <p>The public HTTPS URL of the thumbnail. The URL can contain up to 2,048 characters. Omit the port or use port 443 to ensure that the file can be downloaded without logon. Do not include user credentials, control characters, or URL fragments.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/media/appointment-thumb.jpg">https://example.com/media/appointment-thumb.jpg</a></p>
         */
        @NameInMap("ThumbnailUrl")
        public String thumbnailUrl;

        public static SendRcsMessageRequestContentRichCardStandaloneCardCardContentMediaContentInfo build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentRichCardStandaloneCardCardContentMediaContentInfo self = new SendRcsMessageRequestContentRichCardStandaloneCardCardContentMediaContentInfo();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentMediaContentInfo setFileUrl(String fileUrl) {
            this.fileUrl = fileUrl;
            return this;
        }
        public String getFileUrl() {
            return this.fileUrl;
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentMediaContentInfo setThumbnailUrl(String thumbnailUrl) {
            this.thumbnailUrl = thumbnailUrl;
            return this;
        }
        public String getThumbnailUrl() {
            return this.thumbnailUrl;
        }

    }

    public static class SendRcsMessageRequestContentRichCardStandaloneCardCardContentMedia extends TeaModel {
        /**
         * <p>The media file information. Provide the URL of the original file. You can also provide the URL of the thumbnail.</p>
         */
        @NameInMap("ContentInfo")
        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentMediaContentInfo contentInfo;

        /**
         * <p>The height of the media in the card. This parameter is required when media is used. Valid values: SHORT (short), MEDIUM (medium), and TALL (tall).</p>
         * 
         * <strong>example:</strong>
         * <p>MEDIUM</p>
         */
        @NameInMap("Height")
        public String height;

        public static SendRcsMessageRequestContentRichCardStandaloneCardCardContentMedia build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentRichCardStandaloneCardCardContentMedia self = new SendRcsMessageRequestContentRichCardStandaloneCardCardContentMedia();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentMedia setContentInfo(SendRcsMessageRequestContentRichCardStandaloneCardCardContentMediaContentInfo contentInfo) {
            this.contentInfo = contentInfo;
            return this;
        }
        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentMediaContentInfo getContentInfo() {
            return this.contentInfo;
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentMedia setHeight(String height) {
            this.height = height;
            return this;
        }
        public String getHeight() {
            return this.height;
        }

    }

    public static class SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionCreateCalendarEventAction extends TeaModel {
        /**
         * <p>The supplementary description of the calendar event, such as notes for visiting the store. The description can contain up to 500 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Please arrive at the store 10 minutes in advance</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The end time of the event. Specify the number of milliseconds that have elapsed since 00:00:00 UTC on January 1, 1970. The end time must be later than the start time.</p>
         * 
         * <strong>example:</strong>
         * <p>1796094000000</p>
         */
        @NameInMap("EndTime")
        public Long endTime;

        /**
         * <p>The start time of the event. Specify the number of milliseconds that have elapsed since 00:00:00 UTC on January 1, 1970. Convert the time to a timestamp based on the time zone of the appointment location.</p>
         * 
         * <strong>example:</strong>
         * <p>1796090400000</p>
         */
        @NameInMap("StartTime")
        public Long startTime;

        /**
         * <p>The title of the calendar event, such as store appointment. This parameter is required when you create a calendar event. The title can contain up to 100 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Store appointment</p>
         */
        @NameInMap("Title")
        public String title;

        public static SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionCreateCalendarEventAction build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionCreateCalendarEventAction self = new SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionCreateCalendarEventAction();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionCreateCalendarEventAction setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionCreateCalendarEventAction setEndTime(Long endTime) {
            this.endTime = endTime;
            return this;
        }
        public Long getEndTime() {
            return this.endTime;
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionCreateCalendarEventAction setStartTime(Long startTime) {
            this.startTime = startTime;
            return this;
        }
        public Long getStartTime() {
            return this.startTime;
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionCreateCalendarEventAction setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

    public static class SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionDialAction extends TeaModel {
        /**
         * <p>The phone number used by the dial button. The number can contain only digits, plus signs (+), asterisks (*), and number signs (#). You can specify a short code supported by the service.</p>
         * 
         * <strong>example:</strong>
         * <p>+12025550124</p>
         */
        @NameInMap("PhoneNumber")
        public String phoneNumber;

        public static SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionDialAction build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionDialAction self = new SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionDialAction();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionDialAction setPhoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }
        public String getPhoneNumber() {
            return this.phoneNumber;
        }

    }

    public static class SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionOpenUrlAction extends TeaModel {
        /**
         * <p>The method used to open the link. BROWSER indicates that a browser is used. WEBVIEW indicates that an in-app web page is used. If you select WEBVIEW, you must also specify WebviewViewMode.</p>
         * 
         * <strong>example:</strong>
         * <p>WEBVIEW</p>
         */
        @NameInMap("Application")
        public String application;

        /**
         * <p>The description of the in-app web page. You can specify this parameter only when Application is set to WEBVIEW. The description can contain up to 2,048 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Appointment details</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The HTTP or HTTPS URL that is opened after the user clicks the button. The URL can contain up to 2,048 characters. Do not include user credentials or control characters.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/appointments/APPT-001">https://example.com/appointments/APPT-001</a></p>
         */
        @NameInMap("Url")
        public String url;

        /**
         * <p>The display mode of the in-app web page. This parameter is required when Application is set to WEBVIEW. Valid values: FULL (full screen), HALF (half screen), and TALL (tall screen). Omit this parameter if a browser is used.</p>
         * 
         * <strong>example:</strong>
         * <p>HALF</p>
         */
        @NameInMap("WebviewViewMode")
        public String webviewViewMode;

        public static SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionOpenUrlAction build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionOpenUrlAction self = new SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionOpenUrlAction();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionOpenUrlAction setApplication(String application) {
            this.application = application;
            return this;
        }
        public String getApplication() {
            return this.application;
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionOpenUrlAction setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionOpenUrlAction setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionOpenUrlAction setWebviewViewMode(String webviewViewMode) {
            this.webviewViewMode = webviewViewMode;
            return this;
        }
        public String getWebviewViewMode() {
            return this.webviewViewMode;
        }

    }

    public static class SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionViewLocationActionLatLong extends TeaModel {
        /**
         * <p>The latitude of the destination, in degrees. Valid values: -90 to 90. A positive value indicates north latitude, and a negative value indicates south latitude.</p>
         * 
         * <strong>example:</strong>
         * <p>1.2868</p>
         */
        @NameInMap("Latitude")
        public Double latitude;

        /**
         * <p>The longitude of the destination, in degrees. Valid values: -180 to 180. A positive value indicates east longitude, and a negative value indicates west longitude.</p>
         * 
         * <strong>example:</strong>
         * <p>103.8545</p>
         */
        @NameInMap("Longitude")
        public Double longitude;

        public static SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionViewLocationActionLatLong build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionViewLocationActionLatLong self = new SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionViewLocationActionLatLong();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionViewLocationActionLatLong setLatitude(Double latitude) {
            this.latitude = latitude;
            return this;
        }
        public Double getLatitude() {
            return this.latitude;
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionViewLocationActionLatLong setLongitude(Double longitude) {
            this.longitude = longitude;
            return this;
        }
        public Double getLongitude() {
            return this.longitude;
        }

    }

    public static class SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionViewLocationAction extends TeaModel {
        /**
         * <p>The name of the place displayed on the map marker, such as the store name. The label can contain up to 2,048 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample store</p>
         */
        @NameInMap("Label")
        public String label;

        /**
         * <p>The latitude and longitude of the destination. Specify both Latitude and Longitude. If you use coordinates, omit the Query parameter.</p>
         */
        @NameInMap("LatLong")
        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionViewLocationActionLatLong latLong;

        /**
         * <p>The map search keyword, such as a place name or a detailed address. The keyword can contain up to 2,048 characters. This parameter and the LatLong parameter are mutually exclusive.</p>
         * 
         * <strong>example:</strong>
         * <p>Marina Bay, Singapore</p>
         */
        @NameInMap("Query")
        public String query;

        public static SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionViewLocationAction build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionViewLocationAction self = new SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionViewLocationAction();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionViewLocationAction setLabel(String label) {
            this.label = label;
            return this;
        }
        public String getLabel() {
            return this.label;
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionViewLocationAction setLatLong(SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionViewLocationActionLatLong latLong) {
            this.latLong = latLong;
            return this;
        }
        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionViewLocationActionLatLong getLatLong() {
            return this.latLong;
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionViewLocationAction setQuery(String query) {
            this.query = query;
            return this;
        }
        public String getQuery() {
            return this.query;
        }

    }

    public static class SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsAction extends TeaModel {
        /**
         * <p>Invites the user to create a calendar event. Specify the event title, start time, and end time. You can also add a description.</p>
         */
        @NameInMap("CreateCalendarEventAction")
        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionCreateCalendarEventAction createCalendarEventAction;

        /**
         * <p>Opens the dialer interface. If you select this action, specify the target number in the PhoneNumber parameter.</p>
         */
        @NameInMap("DialAction")
        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionDialAction dialAction;

        /**
         * <p>The fallback HTTPS URL that is opened when the terminal cannot perform the specified action. The URL can contain up to 2,048 characters. Do not include user credentials or control characters.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/appointments/APPT-001">https://example.com/appointments/APPT-001</a></p>
         */
        @NameInMap("FallbackUrl")
        public String fallbackUrl;

        /**
         * <p>Opens the specified web page. Specify the Url parameter. You can use the Application parameter to specify how the URL is opened.</p>
         */
        @NameInMap("OpenUrlAction")
        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionOpenUrlAction openUrlAction;

        /**
         * <p>The business data returned when the user clicks the action button. Encode 1 to 1,536 bytes of data into a standard Base64 string. Retain the required equal signs at the end. The encoded string can contain up to 2,048 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>dmlldw==</p>
         */
        @NameInMap("PostbackData")
        public String postbackData;

        /**
         * <p>Invites the user to share the current location. If you select this action, pass an empty object {}. The user decides whether to share the location.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("ShareLocationAction")
        public java.util.Map<String, ?> shareLocationAction;

        /**
         * <p>The text displayed on the action button, such as view appointment. This parameter is required when you set an action. The text can contain up to 25 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>View appointment</p>
         */
        @NameInMap("Text")
        public String text;

        /**
         * <p>Opens a map to view the specified location. Specify the latitude and longitude by using LatLong, or search for a place by using Query. You can specify only one of them.</p>
         */
        @NameInMap("ViewLocationAction")
        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionViewLocationAction viewLocationAction;

        public static SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsAction build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsAction self = new SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsAction();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsAction setCreateCalendarEventAction(SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionCreateCalendarEventAction createCalendarEventAction) {
            this.createCalendarEventAction = createCalendarEventAction;
            return this;
        }
        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionCreateCalendarEventAction getCreateCalendarEventAction() {
            return this.createCalendarEventAction;
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsAction setDialAction(SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionDialAction dialAction) {
            this.dialAction = dialAction;
            return this;
        }
        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionDialAction getDialAction() {
            return this.dialAction;
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsAction setFallbackUrl(String fallbackUrl) {
            this.fallbackUrl = fallbackUrl;
            return this;
        }
        public String getFallbackUrl() {
            return this.fallbackUrl;
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsAction setOpenUrlAction(SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionOpenUrlAction openUrlAction) {
            this.openUrlAction = openUrlAction;
            return this;
        }
        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionOpenUrlAction getOpenUrlAction() {
            return this.openUrlAction;
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsAction setPostbackData(String postbackData) {
            this.postbackData = postbackData;
            return this;
        }
        public String getPostbackData() {
            return this.postbackData;
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsAction setShareLocationAction(java.util.Map<String, ?> shareLocationAction) {
            this.shareLocationAction = shareLocationAction;
            return this;
        }
        public java.util.Map<String, ?> getShareLocationAction() {
            return this.shareLocationAction;
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsAction setText(String text) {
            this.text = text;
            return this;
        }
        public String getText() {
            return this.text;
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsAction setViewLocationAction(SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionViewLocationAction viewLocationAction) {
            this.viewLocationAction = viewLocationAction;
            return this;
        }
        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionViewLocationAction getViewLocationAction() {
            return this.viewLocationAction;
        }

    }

    public static class SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsReply extends TeaModel {
        /**
         * <p>The business data returned when the user selects the suggested reply. Encode 1 to 1,536 bytes of data into a standard Base64 string. Retain the required equal signs at the end. The encoded string can contain up to 2,048 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Y29uZmlybQ==</p>
         */
        @NameInMap("PostbackData")
        public String postbackData;

        /**
         * <p>The display text of the suggested reply, such as confirm store visit. This parameter is required when you set a suggested reply. The text can contain up to 25 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Confirm store visit</p>
         */
        @NameInMap("Text")
        public String text;

        public static SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsReply build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsReply self = new SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsReply();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsReply setPostbackData(String postbackData) {
            this.postbackData = postbackData;
            return this;
        }
        public String getPostbackData() {
            return this.postbackData;
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsReply setText(String text) {
            this.text = text;
            return this;
        }
        public String getText() {
            return this.text;
        }

    }

    public static class SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestions extends TeaModel {
        /**
         * <p>The action button. This parameter and the Reply parameter are mutually exclusive. Specify the Text and PostbackData parameters, and then select an action from opening a URL, dialing a number, viewing a location, sharing a location, or creating a calendar event.</p>
         */
        @NameInMap("Action")
        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsAction action;

        /**
         * <p>The suggested reply. This parameter and the Action parameter are mutually exclusive. Specify the Text parameter for the reply text that the user can select, and the PostbackData parameter used to identify the option.</p>
         */
        @NameInMap("Reply")
        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsReply reply;

        /**
         * <p>Persistent display applies only to message-level suggestions for text messages. For in-card suggestions, omit this field and do not pass PERSISTENT.</p>
         * 
         * <strong>example:</strong>
         * <p>PERSISTENT</p>
         */
        @NameInMap("SuggestionDisplay")
        public String suggestionDisplay;

        public static SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestions build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestions self = new SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestions();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestions setAction(SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsAction action) {
            this.action = action;
            return this;
        }
        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsAction getAction() {
            return this.action;
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestions setReply(SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsReply reply) {
            this.reply = reply;
            return this;
        }
        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsReply getReply() {
            return this.reply;
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestions setSuggestionDisplay(String suggestionDisplay) {
            this.suggestionDisplay = suggestionDisplay;
            return this;
        }
        public String getSuggestionDisplay() {
            return this.suggestionDisplay;
        }

    }

    public static class SendRcsMessageRequestContentRichCardStandaloneCardCardContent extends TeaModel {
        /**
         * <p>The descriptive text of the card, such as appointment notes. Maximum of 2,000 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Please arrive at the store 10 minutes in advance</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The image or video displayed in the card. When using media, specify both ContentInfo and Height.</p>
         */
        @NameInMap("Media")
        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentMedia media;

        /**
         * <p>The list of suggestions for the current card. Each card supports up to 4 suggestions, which are counted separately from message-level suggestions. For each item, select a suggested reply or an action button.</p>
         */
        @NameInMap("Suggestions")
        public java.util.List<SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestions> suggestions;

        /**
         * <p>The title of the card. Maximum of 200 characters. You must specify at least the title or media.</p>
         * 
         * <strong>example:</strong>
         * <p>Appointment reminder</p>
         */
        @NameInMap("Title")
        public String title;

        public static SendRcsMessageRequestContentRichCardStandaloneCardCardContent build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentRichCardStandaloneCardCardContent self = new SendRcsMessageRequestContentRichCardStandaloneCardCardContent();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContent setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContent setMedia(SendRcsMessageRequestContentRichCardStandaloneCardCardContentMedia media) {
            this.media = media;
            return this;
        }
        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentMedia getMedia() {
            return this.media;
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContent setSuggestions(java.util.List<SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestions> suggestions) {
            this.suggestions = suggestions;
            return this;
        }
        public java.util.List<SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestions> getSuggestions() {
            return this.suggestions;
        }

        public SendRcsMessageRequestContentRichCardStandaloneCardCardContent setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

    public static class SendRcsMessageRequestContentRichCardStandaloneCard extends TeaModel {
        /**
         * <p>The content of the standalone card. You must provide at least a title or media. You can also add a description and in-card suggestions.</p>
         */
        @NameInMap("CardContent")
        public SendRcsMessageRequestContentRichCardStandaloneCardCardContent cardContent;

        /**
         * <p>The layout of the standalone card. HORIZONTAL indicates a horizontal layout. You must specify ThumbnailImageAlignment, and the card cannot contain only media. VERTICAL indicates a vertical layout. Omit ThumbnailImageAlignment.</p>
         * 
         * <strong>example:</strong>
         * <p>HORIZONTAL</p>
         */
        @NameInMap("CardOrientation")
        public String cardOrientation;

        /**
         * <p>The thumbnail alignment for horizontal cards. LEFT indicates left-aligned, and RIGHT indicates right-aligned. This parameter is required only when CardOrientation is set to HORIZONTAL. Omit this parameter for vertical layouts.</p>
         * 
         * <strong>example:</strong>
         * <p>LEFT</p>
         */
        @NameInMap("ThumbnailImageAlignment")
        public String thumbnailImageAlignment;

        public static SendRcsMessageRequestContentRichCardStandaloneCard build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentRichCardStandaloneCard self = new SendRcsMessageRequestContentRichCardStandaloneCard();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentRichCardStandaloneCard setCardContent(SendRcsMessageRequestContentRichCardStandaloneCardCardContent cardContent) {
            this.cardContent = cardContent;
            return this;
        }
        public SendRcsMessageRequestContentRichCardStandaloneCardCardContent getCardContent() {
            return this.cardContent;
        }

        public SendRcsMessageRequestContentRichCardStandaloneCard setCardOrientation(String cardOrientation) {
            this.cardOrientation = cardOrientation;
            return this;
        }
        public String getCardOrientation() {
            return this.cardOrientation;
        }

        public SendRcsMessageRequestContentRichCardStandaloneCard setThumbnailImageAlignment(String thumbnailImageAlignment) {
            this.thumbnailImageAlignment = thumbnailImageAlignment;
            return this;
        }
        public String getThumbnailImageAlignment() {
            return this.thumbnailImageAlignment;
        }

    }

    public static class SendRcsMessageRequestContentRichCard extends TeaModel {
        /**
         * <p>The carousel card. When sending a carousel message, specify the card width in CardWidth and the list of cards in CardContents.</p>
         */
        @NameInMap("CarouselCard")
        public SendRcsMessageRequestContentRichCardCarouselCard carouselCard;

        /**
         * <p>The standalone card. When sending a standalone card, specify the card orientation in CardOrientation and the card content in CardContent.</p>
         */
        @NameInMap("StandaloneCard")
        public SendRcsMessageRequestContentRichCardStandaloneCard standaloneCard;

        public static SendRcsMessageRequestContentRichCard build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentRichCard self = new SendRcsMessageRequestContentRichCard();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentRichCard setCarouselCard(SendRcsMessageRequestContentRichCardCarouselCard carouselCard) {
            this.carouselCard = carouselCard;
            return this;
        }
        public SendRcsMessageRequestContentRichCardCarouselCard getCarouselCard() {
            return this.carouselCard;
        }

        public SendRcsMessageRequestContentRichCard setStandaloneCard(SendRcsMessageRequestContentRichCardStandaloneCard standaloneCard) {
            this.standaloneCard = standaloneCard;
            return this;
        }
        public SendRcsMessageRequestContentRichCardStandaloneCard getStandaloneCard() {
            return this.standaloneCard;
        }

    }

    public static class SendRcsMessageRequestContentSuggestionsActionCreateCalendarEventAction extends TeaModel {
        /**
         * <p>The supplementary description of the calendar event, such as notes for visiting the store. The description can contain up to 500 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Please arrive at the store 10 minutes in advance</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The end time of the event. Specify the number of milliseconds that have elapsed since 00:00:00 UTC on January 1, 1970. The end time must be later than the start time.</p>
         * 
         * <strong>example:</strong>
         * <p>1796094000000</p>
         */
        @NameInMap("EndTime")
        public Long endTime;

        /**
         * <p>The start time of the event. Specify the number of milliseconds that have elapsed since 00:00:00 UTC on January 1, 1970. Convert the time to a timestamp based on the time zone of the appointment location.</p>
         * 
         * <strong>example:</strong>
         * <p>1796090400000</p>
         */
        @NameInMap("StartTime")
        public Long startTime;

        /**
         * <p>The title of the calendar event, such as store appointment. This parameter is required when you create a calendar event. The title can contain up to 100 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Store appointment</p>
         */
        @NameInMap("Title")
        public String title;

        public static SendRcsMessageRequestContentSuggestionsActionCreateCalendarEventAction build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentSuggestionsActionCreateCalendarEventAction self = new SendRcsMessageRequestContentSuggestionsActionCreateCalendarEventAction();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentSuggestionsActionCreateCalendarEventAction setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public SendRcsMessageRequestContentSuggestionsActionCreateCalendarEventAction setEndTime(Long endTime) {
            this.endTime = endTime;
            return this;
        }
        public Long getEndTime() {
            return this.endTime;
        }

        public SendRcsMessageRequestContentSuggestionsActionCreateCalendarEventAction setStartTime(Long startTime) {
            this.startTime = startTime;
            return this;
        }
        public Long getStartTime() {
            return this.startTime;
        }

        public SendRcsMessageRequestContentSuggestionsActionCreateCalendarEventAction setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

    public static class SendRcsMessageRequestContentSuggestionsActionDialAction extends TeaModel {
        /**
         * <p>The phone number used by the dial button. The number can contain only digits, plus signs (+), asterisks (*), and number signs (#). You can specify a short code supported by the service.</p>
         * 
         * <strong>example:</strong>
         * <p>+12025550124</p>
         */
        @NameInMap("PhoneNumber")
        public String phoneNumber;

        public static SendRcsMessageRequestContentSuggestionsActionDialAction build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentSuggestionsActionDialAction self = new SendRcsMessageRequestContentSuggestionsActionDialAction();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentSuggestionsActionDialAction setPhoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }
        public String getPhoneNumber() {
            return this.phoneNumber;
        }

    }

    public static class SendRcsMessageRequestContentSuggestionsActionOpenUrlAction extends TeaModel {
        /**
         * <p>The method used to open the link. BROWSER indicates that a browser is used. WEBVIEW indicates that an in-app web page is used. If you select WEBVIEW, you must also specify WebviewViewMode.</p>
         * 
         * <strong>example:</strong>
         * <p>WEBVIEW</p>
         */
        @NameInMap("Application")
        public String application;

        /**
         * <p>The description of the in-app web page. You can specify this parameter only when Application is set to WEBVIEW. The description can contain up to 2,048 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Appointment details</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The HTTP or HTTPS URL that is opened after the user clicks the button. The URL can contain up to 2,048 characters. Do not include user credentials or control characters.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/appointments/APPT-001">https://example.com/appointments/APPT-001</a></p>
         */
        @NameInMap("Url")
        public String url;

        /**
         * <p>The display mode of the in-app web page. This parameter is required when Application is set to WEBVIEW. Valid values: FULL (full screen), HALF (half screen), and TALL (tall screen). Omit this parameter if a browser is used.</p>
         * 
         * <strong>example:</strong>
         * <p>HALF</p>
         */
        @NameInMap("WebviewViewMode")
        public String webviewViewMode;

        public static SendRcsMessageRequestContentSuggestionsActionOpenUrlAction build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentSuggestionsActionOpenUrlAction self = new SendRcsMessageRequestContentSuggestionsActionOpenUrlAction();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentSuggestionsActionOpenUrlAction setApplication(String application) {
            this.application = application;
            return this;
        }
        public String getApplication() {
            return this.application;
        }

        public SendRcsMessageRequestContentSuggestionsActionOpenUrlAction setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public SendRcsMessageRequestContentSuggestionsActionOpenUrlAction setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

        public SendRcsMessageRequestContentSuggestionsActionOpenUrlAction setWebviewViewMode(String webviewViewMode) {
            this.webviewViewMode = webviewViewMode;
            return this;
        }
        public String getWebviewViewMode() {
            return this.webviewViewMode;
        }

    }

    public static class SendRcsMessageRequestContentSuggestionsActionViewLocationActionLatLong extends TeaModel {
        /**
         * <p>The latitude of the destination, in degrees. Valid values: -90 to 90. A positive value indicates north latitude, and a negative value indicates south latitude.</p>
         * 
         * <strong>example:</strong>
         * <p>1.2868</p>
         */
        @NameInMap("Latitude")
        public Double latitude;

        /**
         * <p>The longitude of the destination, in degrees. Valid values: -180 to 180. A positive value indicates east longitude, and a negative value indicates west longitude.</p>
         * 
         * <strong>example:</strong>
         * <p>103.8545</p>
         */
        @NameInMap("Longitude")
        public Double longitude;

        public static SendRcsMessageRequestContentSuggestionsActionViewLocationActionLatLong build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentSuggestionsActionViewLocationActionLatLong self = new SendRcsMessageRequestContentSuggestionsActionViewLocationActionLatLong();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentSuggestionsActionViewLocationActionLatLong setLatitude(Double latitude) {
            this.latitude = latitude;
            return this;
        }
        public Double getLatitude() {
            return this.latitude;
        }

        public SendRcsMessageRequestContentSuggestionsActionViewLocationActionLatLong setLongitude(Double longitude) {
            this.longitude = longitude;
            return this;
        }
        public Double getLongitude() {
            return this.longitude;
        }

    }

    public static class SendRcsMessageRequestContentSuggestionsActionViewLocationAction extends TeaModel {
        /**
         * <p>The name of the place displayed on the map marker, such as the store name. The label can contain up to 2,048 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample store</p>
         */
        @NameInMap("Label")
        public String label;

        /**
         * <p>The latitude and longitude of the destination. Specify both Latitude and Longitude. If you use coordinates, omit the Query parameter.</p>
         */
        @NameInMap("LatLong")
        public SendRcsMessageRequestContentSuggestionsActionViewLocationActionLatLong latLong;

        /**
         * <p>The map search keyword, such as a place name or a detailed address. The keyword can contain up to 2,048 characters. This parameter and the LatLong parameter are mutually exclusive.</p>
         * 
         * <strong>example:</strong>
         * <p>Marina Bay, Singapore</p>
         */
        @NameInMap("Query")
        public String query;

        public static SendRcsMessageRequestContentSuggestionsActionViewLocationAction build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentSuggestionsActionViewLocationAction self = new SendRcsMessageRequestContentSuggestionsActionViewLocationAction();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentSuggestionsActionViewLocationAction setLabel(String label) {
            this.label = label;
            return this;
        }
        public String getLabel() {
            return this.label;
        }

        public SendRcsMessageRequestContentSuggestionsActionViewLocationAction setLatLong(SendRcsMessageRequestContentSuggestionsActionViewLocationActionLatLong latLong) {
            this.latLong = latLong;
            return this;
        }
        public SendRcsMessageRequestContentSuggestionsActionViewLocationActionLatLong getLatLong() {
            return this.latLong;
        }

        public SendRcsMessageRequestContentSuggestionsActionViewLocationAction setQuery(String query) {
            this.query = query;
            return this;
        }
        public String getQuery() {
            return this.query;
        }

    }

    public static class SendRcsMessageRequestContentSuggestionsAction extends TeaModel {
        /**
         * <p>Invites the user to create a calendar event. Specify the event title, start time, and end time. You can also add a description.</p>
         */
        @NameInMap("CreateCalendarEventAction")
        public SendRcsMessageRequestContentSuggestionsActionCreateCalendarEventAction createCalendarEventAction;

        /**
         * <p>Opens the dialer interface. If you select this action, specify the target number in the PhoneNumber parameter.</p>
         */
        @NameInMap("DialAction")
        public SendRcsMessageRequestContentSuggestionsActionDialAction dialAction;

        /**
         * <p>The fallback HTTPS URL that is opened when the terminal cannot perform the specified action. The URL can contain up to 2,048 characters. Do not include user credentials or control characters.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/appointments/APPT-001">https://example.com/appointments/APPT-001</a></p>
         */
        @NameInMap("FallbackUrl")
        public String fallbackUrl;

        /**
         * <p>Opens the specified web page. Specify the Url parameter. You can use the Application parameter to specify how the URL is opened.</p>
         */
        @NameInMap("OpenUrlAction")
        public SendRcsMessageRequestContentSuggestionsActionOpenUrlAction openUrlAction;

        /**
         * <p>The business data returned when the user clicks the action button. Encode 1 to 1,536 bytes of data into a standard Base64 string. Retain the required equal signs at the end. The encoded string can contain up to 2,048 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>dmlldw==</p>
         */
        @NameInMap("PostbackData")
        public String postbackData;

        /**
         * <p>Invites the user to share the current location. If you select this action, pass an empty object {}. The user decides whether to share the location.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("ShareLocationAction")
        public java.util.Map<String, ?> shareLocationAction;

        /**
         * <p>The text displayed on the action button, such as view appointment. This parameter is required when you set an action. The text can contain up to 25 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>View appointment</p>
         */
        @NameInMap("Text")
        public String text;

        /**
         * <p>Opens a map to view the specified location. Specify the latitude and longitude by using LatLong, or search for a place by using Query. You can specify only one of them.</p>
         */
        @NameInMap("ViewLocationAction")
        public SendRcsMessageRequestContentSuggestionsActionViewLocationAction viewLocationAction;

        public static SendRcsMessageRequestContentSuggestionsAction build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentSuggestionsAction self = new SendRcsMessageRequestContentSuggestionsAction();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentSuggestionsAction setCreateCalendarEventAction(SendRcsMessageRequestContentSuggestionsActionCreateCalendarEventAction createCalendarEventAction) {
            this.createCalendarEventAction = createCalendarEventAction;
            return this;
        }
        public SendRcsMessageRequestContentSuggestionsActionCreateCalendarEventAction getCreateCalendarEventAction() {
            return this.createCalendarEventAction;
        }

        public SendRcsMessageRequestContentSuggestionsAction setDialAction(SendRcsMessageRequestContentSuggestionsActionDialAction dialAction) {
            this.dialAction = dialAction;
            return this;
        }
        public SendRcsMessageRequestContentSuggestionsActionDialAction getDialAction() {
            return this.dialAction;
        }

        public SendRcsMessageRequestContentSuggestionsAction setFallbackUrl(String fallbackUrl) {
            this.fallbackUrl = fallbackUrl;
            return this;
        }
        public String getFallbackUrl() {
            return this.fallbackUrl;
        }

        public SendRcsMessageRequestContentSuggestionsAction setOpenUrlAction(SendRcsMessageRequestContentSuggestionsActionOpenUrlAction openUrlAction) {
            this.openUrlAction = openUrlAction;
            return this;
        }
        public SendRcsMessageRequestContentSuggestionsActionOpenUrlAction getOpenUrlAction() {
            return this.openUrlAction;
        }

        public SendRcsMessageRequestContentSuggestionsAction setPostbackData(String postbackData) {
            this.postbackData = postbackData;
            return this;
        }
        public String getPostbackData() {
            return this.postbackData;
        }

        public SendRcsMessageRequestContentSuggestionsAction setShareLocationAction(java.util.Map<String, ?> shareLocationAction) {
            this.shareLocationAction = shareLocationAction;
            return this;
        }
        public java.util.Map<String, ?> getShareLocationAction() {
            return this.shareLocationAction;
        }

        public SendRcsMessageRequestContentSuggestionsAction setText(String text) {
            this.text = text;
            return this;
        }
        public String getText() {
            return this.text;
        }

        public SendRcsMessageRequestContentSuggestionsAction setViewLocationAction(SendRcsMessageRequestContentSuggestionsActionViewLocationAction viewLocationAction) {
            this.viewLocationAction = viewLocationAction;
            return this;
        }
        public SendRcsMessageRequestContentSuggestionsActionViewLocationAction getViewLocationAction() {
            return this.viewLocationAction;
        }

    }

    public static class SendRcsMessageRequestContentSuggestionsReply extends TeaModel {
        /**
         * <p>The business data returned when the user selects the suggested reply. Encode 1 to 1,536 bytes of data into a standard Base64 string. Retain the required equal signs at the end. The encoded string can contain up to 2,048 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Y29uZmlybQ==</p>
         */
        @NameInMap("PostbackData")
        public String postbackData;

        /**
         * <p>The display text of the suggested reply, such as confirm store visit. This parameter is required when you set a suggested reply. The text can contain up to 25 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Confirm store visit</p>
         */
        @NameInMap("Text")
        public String text;

        public static SendRcsMessageRequestContentSuggestionsReply build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentSuggestionsReply self = new SendRcsMessageRequestContentSuggestionsReply();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentSuggestionsReply setPostbackData(String postbackData) {
            this.postbackData = postbackData;
            return this;
        }
        public String getPostbackData() {
            return this.postbackData;
        }

        public SendRcsMessageRequestContentSuggestionsReply setText(String text) {
            this.text = text;
            return this;
        }
        public String getText() {
            return this.text;
        }

    }

    public static class SendRcsMessageRequestContentSuggestions extends TeaModel {
        /**
         * <p>The action button. This parameter and the Reply parameter are mutually exclusive. Specify the Text and PostbackData parameters, and then select an action from opening a URL, dialing a number, viewing a location, sharing a location, or creating a calendar event.</p>
         */
        @NameInMap("Action")
        public SendRcsMessageRequestContentSuggestionsAction action;

        /**
         * <p>The suggested reply. This parameter and the Action parameter are mutually exclusive. Specify the Text parameter for the reply text that the user can select, and the PostbackData parameter used to identify the option.</p>
         */
        @NameInMap("Reply")
        public SendRcsMessageRequestContentSuggestionsReply reply;

        /**
         * <p>The display mode of the suggestion. You can set this parameter to PERSISTENT only for message-level suggestions of TEXT messages, which indicates that the suggestions are persistently displayed. A maximum of four persistent suggestions can be set. Omit this parameter in other cases.</p>
         * 
         * <strong>example:</strong>
         * <p>PERSISTENT</p>
         */
        @NameInMap("SuggestionDisplay")
        public String suggestionDisplay;

        public static SendRcsMessageRequestContentSuggestions build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContentSuggestions self = new SendRcsMessageRequestContentSuggestions();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContentSuggestions setAction(SendRcsMessageRequestContentSuggestionsAction action) {
            this.action = action;
            return this;
        }
        public SendRcsMessageRequestContentSuggestionsAction getAction() {
            return this.action;
        }

        public SendRcsMessageRequestContentSuggestions setReply(SendRcsMessageRequestContentSuggestionsReply reply) {
            this.reply = reply;
            return this;
        }
        public SendRcsMessageRequestContentSuggestionsReply getReply() {
            return this.reply;
        }

        public SendRcsMessageRequestContentSuggestions setSuggestionDisplay(String suggestionDisplay) {
            this.suggestionDisplay = suggestionDisplay;
            return this;
        }
        public String getSuggestionDisplay() {
            return this.suggestionDisplay;
        }

    }

    public static class SendRcsMessageRequestContent extends TeaModel {
        /**
         * <p>The image or video of the standalone media message. This parameter is required when Type is set to MEDIA. Specify the ContentInfo parameter and omit the Height parameter.</p>
         */
        @NameInMap("Media")
        public SendRcsMessageRequestContentMedia media;

        /**
         * <p>The rich media card. If Type is CARD, specify only StandaloneCard. If Type is CAROUSEL, specify only CarouselCard.</p>
         */
        @NameInMap("RichCard")
        public SendRcsMessageRequestContentRichCard richCard;

        /**
         * <p>The list of message-level suggestions. A maximum of 11 suggestions are supported and displayed in the array order. For each item, select either a suggested reply or an action button.</p>
         */
        @NameInMap("Suggestions")
        public java.util.List<SendRcsMessageRequestContentSuggestions> suggestions;

        /**
         * <p>The body of the text message. This parameter is required when Type is set to TEXT. The body can contain up to 3,072 characters and cannot consist entirely of whitespace characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Your appointment is scheduled for 10:00 AM tomorrow. Please confirm whether you will visit the store</p>
         */
        @NameInMap("Text")
        public String text;

        /**
         * <p>The message type. This parameter is required and case-sensitive. TEXT indicates a text message. Specify the Text parameter. MEDIA indicates a standalone media message. Specify the Media parameter. CARD indicates a standalone card. Specify the RichCard.StandaloneCard parameter. CAROUSEL indicates a carousel card. Specify the RichCard.CarouselCard parameter. Specify only the content that corresponds to the message type.</p>
         * 
         * <strong>example:</strong>
         * <p>TEXT</p>
         */
        @NameInMap("Type")
        public String type;

        public static SendRcsMessageRequestContent build(java.util.Map<String, ?> map) throws Exception {
            SendRcsMessageRequestContent self = new SendRcsMessageRequestContent();
            return TeaModel.build(map, self);
        }

        public SendRcsMessageRequestContent setMedia(SendRcsMessageRequestContentMedia media) {
            this.media = media;
            return this;
        }
        public SendRcsMessageRequestContentMedia getMedia() {
            return this.media;
        }

        public SendRcsMessageRequestContent setRichCard(SendRcsMessageRequestContentRichCard richCard) {
            this.richCard = richCard;
            return this;
        }
        public SendRcsMessageRequestContentRichCard getRichCard() {
            return this.richCard;
        }

        public SendRcsMessageRequestContent setSuggestions(java.util.List<SendRcsMessageRequestContentSuggestions> suggestions) {
            this.suggestions = suggestions;
            return this;
        }
        public java.util.List<SendRcsMessageRequestContentSuggestions> getSuggestions() {
            return this.suggestions;
        }

        public SendRcsMessageRequestContent setText(String text) {
            this.text = text;
            return this;
        }
        public String getText() {
            return this.text;
        }

        public SendRcsMessageRequestContent setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
