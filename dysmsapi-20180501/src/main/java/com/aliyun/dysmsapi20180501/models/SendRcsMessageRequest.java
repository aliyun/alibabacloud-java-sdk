// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20180501.models;

import com.aliyun.tea.*;

public class SendRcsMessageRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>demo-agent</p>
     */
    @NameInMap("AgentId")
    public String agentId;

    @NameInMap("Content")
    public SendRcsMessageRequestContent content;

    /**
     * <strong>example:</strong>
     * <p>APPT-001</p>
     */
    @NameInMap("Extra")
    public String extra;

    /**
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
         * <strong>example:</strong>
         * <p><a href="https://example.com/media/appointment.jpg">https://example.com/media/appointment.jpg</a></p>
         */
        @NameInMap("FileUrl")
        public String fileUrl;

        /**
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
        @NameInMap("ContentInfo")
        public SendRcsMessageRequestContentMediaContentInfo contentInfo;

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
         * <strong>example:</strong>
         * <p><a href="https://example.com/media/appointment.jpg">https://example.com/media/appointment.jpg</a></p>
         */
        @NameInMap("FileUrl")
        public String fileUrl;

        /**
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
        @NameInMap("ContentInfo")
        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsMediaContentInfo contentInfo;

        /**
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
         * <strong>example:</strong>
         * <p>请提前十分钟到店。</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <strong>example:</strong>
         * <p>1796094000000</p>
         */
        @NameInMap("EndTime")
        public Long endTime;

        /**
         * <strong>example:</strong>
         * <p>1796090400000</p>
         */
        @NameInMap("StartTime")
        public Long startTime;

        /**
         * <strong>example:</strong>
         * <p>到店预约</p>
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
         * <strong>example:</strong>
         * <p>WEBVIEW</p>
         */
        @NameInMap("Application")
        public String application;

        /**
         * <strong>example:</strong>
         * <p>预约详情</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <strong>example:</strong>
         * <p><a href="https://example.com/appointments/APPT-001">https://example.com/appointments/APPT-001</a></p>
         */
        @NameInMap("Url")
        public String url;

        /**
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
         * <strong>example:</strong>
         * <p>1.2868</p>
         */
        @NameInMap("Latitude")
        public Double latitude;

        /**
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
         * <strong>example:</strong>
         * <p>示例门店</p>
         */
        @NameInMap("Label")
        public String label;

        @NameInMap("LatLong")
        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionViewLocationActionLatLong latLong;

        /**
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
        @NameInMap("CreateCalendarEventAction")
        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionCreateCalendarEventAction createCalendarEventAction;

        @NameInMap("DialAction")
        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionDialAction dialAction;

        /**
         * <strong>example:</strong>
         * <p><a href="https://example.com/appointments/APPT-001">https://example.com/appointments/APPT-001</a></p>
         */
        @NameInMap("FallbackUrl")
        public String fallbackUrl;

        @NameInMap("OpenUrlAction")
        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsActionOpenUrlAction openUrlAction;

        /**
         * <strong>example:</strong>
         * <p>dmlldw==</p>
         */
        @NameInMap("PostbackData")
        public String postbackData;

        @NameInMap("ShareLocationAction")
        public java.util.Map<String, ?> shareLocationAction;

        /**
         * <strong>example:</strong>
         * <p>查看预约</p>
         */
        @NameInMap("Text")
        public String text;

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
         * <strong>example:</strong>
         * <p>Y29uZmlybQ==</p>
         */
        @NameInMap("PostbackData")
        public String postbackData;

        /**
         * <strong>example:</strong>
         * <p>确认到店</p>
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
        @NameInMap("Action")
        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsAction action;

        @NameInMap("Reply")
        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestionsReply reply;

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
         * <strong>example:</strong>
         * <p>请提前十分钟到店。</p>
         */
        @NameInMap("Description")
        public String description;

        @NameInMap("Media")
        public SendRcsMessageRequestContentRichCardCarouselCardCardContentsMedia media;

        @NameInMap("Suggestions")
        public java.util.List<SendRcsMessageRequestContentRichCardCarouselCardCardContentsSuggestions> suggestions;

        /**
         * <strong>example:</strong>
         * <p>预约提醒</p>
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
        @NameInMap("CardContents")
        public java.util.List<SendRcsMessageRequestContentRichCardCarouselCardCardContents> cardContents;

        /**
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
         * <strong>example:</strong>
         * <p><a href="https://example.com/media/appointment.jpg">https://example.com/media/appointment.jpg</a></p>
         */
        @NameInMap("FileUrl")
        public String fileUrl;

        /**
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
        @NameInMap("ContentInfo")
        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentMediaContentInfo contentInfo;

        /**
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
         * <strong>example:</strong>
         * <p>请提前十分钟到店。</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <strong>example:</strong>
         * <p>1796094000000</p>
         */
        @NameInMap("EndTime")
        public Long endTime;

        /**
         * <strong>example:</strong>
         * <p>1796090400000</p>
         */
        @NameInMap("StartTime")
        public Long startTime;

        /**
         * <strong>example:</strong>
         * <p>到店预约</p>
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
         * <strong>example:</strong>
         * <p>WEBVIEW</p>
         */
        @NameInMap("Application")
        public String application;

        /**
         * <strong>example:</strong>
         * <p>预约详情</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <strong>example:</strong>
         * <p><a href="https://example.com/appointments/APPT-001">https://example.com/appointments/APPT-001</a></p>
         */
        @NameInMap("Url")
        public String url;

        /**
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
         * <strong>example:</strong>
         * <p>1.2868</p>
         */
        @NameInMap("Latitude")
        public Double latitude;

        /**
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
         * <strong>example:</strong>
         * <p>示例门店</p>
         */
        @NameInMap("Label")
        public String label;

        @NameInMap("LatLong")
        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionViewLocationActionLatLong latLong;

        /**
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
        @NameInMap("CreateCalendarEventAction")
        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionCreateCalendarEventAction createCalendarEventAction;

        @NameInMap("DialAction")
        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionDialAction dialAction;

        /**
         * <strong>example:</strong>
         * <p><a href="https://example.com/appointments/APPT-001">https://example.com/appointments/APPT-001</a></p>
         */
        @NameInMap("FallbackUrl")
        public String fallbackUrl;

        @NameInMap("OpenUrlAction")
        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsActionOpenUrlAction openUrlAction;

        /**
         * <strong>example:</strong>
         * <p>dmlldw==</p>
         */
        @NameInMap("PostbackData")
        public String postbackData;

        @NameInMap("ShareLocationAction")
        public java.util.Map<String, ?> shareLocationAction;

        /**
         * <strong>example:</strong>
         * <p>查看预约</p>
         */
        @NameInMap("Text")
        public String text;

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
         * <strong>example:</strong>
         * <p>Y29uZmlybQ==</p>
         */
        @NameInMap("PostbackData")
        public String postbackData;

        /**
         * <strong>example:</strong>
         * <p>确认到店</p>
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
        @NameInMap("Action")
        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsAction action;

        @NameInMap("Reply")
        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestionsReply reply;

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
         * <strong>example:</strong>
         * <p>请提前十分钟到店。</p>
         */
        @NameInMap("Description")
        public String description;

        @NameInMap("Media")
        public SendRcsMessageRequestContentRichCardStandaloneCardCardContentMedia media;

        @NameInMap("Suggestions")
        public java.util.List<SendRcsMessageRequestContentRichCardStandaloneCardCardContentSuggestions> suggestions;

        /**
         * <strong>example:</strong>
         * <p>预约提醒</p>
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
        @NameInMap("CardContent")
        public SendRcsMessageRequestContentRichCardStandaloneCardCardContent cardContent;

        /**
         * <strong>example:</strong>
         * <p>HORIZONTAL</p>
         */
        @NameInMap("CardOrientation")
        public String cardOrientation;

        /**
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
        @NameInMap("CarouselCard")
        public SendRcsMessageRequestContentRichCardCarouselCard carouselCard;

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
         * <strong>example:</strong>
         * <p>请提前十分钟到店。</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <strong>example:</strong>
         * <p>1796094000000</p>
         */
        @NameInMap("EndTime")
        public Long endTime;

        /**
         * <strong>example:</strong>
         * <p>1796090400000</p>
         */
        @NameInMap("StartTime")
        public Long startTime;

        /**
         * <strong>example:</strong>
         * <p>到店预约</p>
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
         * <strong>example:</strong>
         * <p>WEBVIEW</p>
         */
        @NameInMap("Application")
        public String application;

        /**
         * <strong>example:</strong>
         * <p>预约详情</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <strong>example:</strong>
         * <p><a href="https://example.com/appointments/APPT-001">https://example.com/appointments/APPT-001</a></p>
         */
        @NameInMap("Url")
        public String url;

        /**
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
         * <strong>example:</strong>
         * <p>1.2868</p>
         */
        @NameInMap("Latitude")
        public Double latitude;

        /**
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
         * <strong>example:</strong>
         * <p>示例门店</p>
         */
        @NameInMap("Label")
        public String label;

        @NameInMap("LatLong")
        public SendRcsMessageRequestContentSuggestionsActionViewLocationActionLatLong latLong;

        /**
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
        @NameInMap("CreateCalendarEventAction")
        public SendRcsMessageRequestContentSuggestionsActionCreateCalendarEventAction createCalendarEventAction;

        @NameInMap("DialAction")
        public SendRcsMessageRequestContentSuggestionsActionDialAction dialAction;

        /**
         * <strong>example:</strong>
         * <p><a href="https://example.com/appointments/APPT-001">https://example.com/appointments/APPT-001</a></p>
         */
        @NameInMap("FallbackUrl")
        public String fallbackUrl;

        @NameInMap("OpenUrlAction")
        public SendRcsMessageRequestContentSuggestionsActionOpenUrlAction openUrlAction;

        /**
         * <strong>example:</strong>
         * <p>dmlldw==</p>
         */
        @NameInMap("PostbackData")
        public String postbackData;

        @NameInMap("ShareLocationAction")
        public java.util.Map<String, ?> shareLocationAction;

        /**
         * <strong>example:</strong>
         * <p>查看预约</p>
         */
        @NameInMap("Text")
        public String text;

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
         * <strong>example:</strong>
         * <p>Y29uZmlybQ==</p>
         */
        @NameInMap("PostbackData")
        public String postbackData;

        /**
         * <strong>example:</strong>
         * <p>确认到店</p>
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
        @NameInMap("Action")
        public SendRcsMessageRequestContentSuggestionsAction action;

        @NameInMap("Reply")
        public SendRcsMessageRequestContentSuggestionsReply reply;

        /**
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
        @NameInMap("Media")
        public SendRcsMessageRequestContentMedia media;

        @NameInMap("RichCard")
        public SendRcsMessageRequestContentRichCard richCard;

        @NameInMap("Suggestions")
        public java.util.List<SendRcsMessageRequestContentSuggestions> suggestions;

        /**
         * <strong>example:</strong>
         * <p>您的预约时间为明天上午10点，请确认是否到店。</p>
         */
        @NameInMap("Text")
        public String text;

        /**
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
