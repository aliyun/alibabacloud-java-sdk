// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aligeniewear_1_0.models;

import com.aliyun.tea.*;

public class PushMessageRequest extends TeaModel {
    @NameInMap("DeviceInfos")
    public PushMessageRequestDeviceInfos deviceInfos;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("Payload")
    public PushMessageRequestPayload payload;

    public static PushMessageRequest build(java.util.Map<String, ?> map) throws Exception {
        PushMessageRequest self = new PushMessageRequest();
        return TeaModel.build(map, self);
    }

    public PushMessageRequest setDeviceInfos(PushMessageRequestDeviceInfos deviceInfos) {
        this.deviceInfos = deviceInfos;
        return this;
    }
    public PushMessageRequestDeviceInfos getDeviceInfos() {
        return this.deviceInfos;
    }

    public PushMessageRequest setPayload(PushMessageRequestPayload payload) {
        this.payload = payload;
        return this;
    }
    public PushMessageRequestPayload getPayload() {
        return this.payload;
    }

    public static class PushMessageRequestDeviceInfos extends TeaModel {
        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("EncodeKey")
        public String encodeKey;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("EncodeType")
        public String encodeType;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("IdType")
        public String idType;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Ids")
        public java.util.List<String> ids;

        public static PushMessageRequestDeviceInfos build(java.util.Map<String, ?> map) throws Exception {
            PushMessageRequestDeviceInfos self = new PushMessageRequestDeviceInfos();
            return TeaModel.build(map, self);
        }

        public PushMessageRequestDeviceInfos setEncodeKey(String encodeKey) {
            this.encodeKey = encodeKey;
            return this;
        }
        public String getEncodeKey() {
            return this.encodeKey;
        }

        public PushMessageRequestDeviceInfos setEncodeType(String encodeType) {
            this.encodeType = encodeType;
            return this;
        }
        public String getEncodeType() {
            return this.encodeType;
        }

        public PushMessageRequestDeviceInfos setIdType(String idType) {
            this.idType = idType;
            return this;
        }
        public String getIdType() {
            return this.idType;
        }

        public PushMessageRequestDeviceInfos setIds(java.util.List<String> ids) {
            this.ids = ids;
            return this;
        }
        public java.util.List<String> getIds() {
            return this.ids;
        }

    }

    public static class PushMessageRequestPayloadSpeak extends TeaModel {
        @NameInMap("Text")
        public String text;

        public static PushMessageRequestPayloadSpeak build(java.util.Map<String, ?> map) throws Exception {
            PushMessageRequestPayloadSpeak self = new PushMessageRequestPayloadSpeak();
            return TeaModel.build(map, self);
        }

        public PushMessageRequestPayloadSpeak setText(String text) {
            this.text = text;
            return this;
        }
        public String getText() {
            return this.text;
        }

    }

    public static class PushMessageRequestPayloadUi extends TeaModel {
        @NameInMap("AppName")
        public String appName;

        @NameInMap("Content")
        public String content;

        @NameInMap("IconUrl")
        public String iconUrl;

        @NameInMap("Title")
        public String title;

        public static PushMessageRequestPayloadUi build(java.util.Map<String, ?> map) throws Exception {
            PushMessageRequestPayloadUi self = new PushMessageRequestPayloadUi();
            return TeaModel.build(map, self);
        }

        public PushMessageRequestPayloadUi setAppName(String appName) {
            this.appName = appName;
            return this;
        }
        public String getAppName() {
            return this.appName;
        }

        public PushMessageRequestPayloadUi setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public PushMessageRequestPayloadUi setIconUrl(String iconUrl) {
            this.iconUrl = iconUrl;
            return this;
        }
        public String getIconUrl() {
            return this.iconUrl;
        }

        public PushMessageRequestPayloadUi setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

    public static class PushMessageRequestPayload extends TeaModel {
        @NameInMap("Speak")
        public PushMessageRequestPayloadSpeak speak;

        @NameInMap("Ui")
        public PushMessageRequestPayloadUi ui;

        public static PushMessageRequestPayload build(java.util.Map<String, ?> map) throws Exception {
            PushMessageRequestPayload self = new PushMessageRequestPayload();
            return TeaModel.build(map, self);
        }

        public PushMessageRequestPayload setSpeak(PushMessageRequestPayloadSpeak speak) {
            this.speak = speak;
            return this;
        }
        public PushMessageRequestPayloadSpeak getSpeak() {
            return this.speak;
        }

        public PushMessageRequestPayload setUi(PushMessageRequestPayloadUi ui) {
            this.ui = ui;
            return this;
        }
        public PushMessageRequestPayloadUi getUi() {
            return this.ui;
        }

    }

}
