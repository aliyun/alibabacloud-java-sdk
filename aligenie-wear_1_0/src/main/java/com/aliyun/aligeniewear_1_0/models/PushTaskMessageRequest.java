// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aligeniewear_1_0.models;

import com.aliyun.tea.*;

public class PushTaskMessageRequest extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("Payload")
    public PushTaskMessageRequestPayload payload;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("pushToken")
    public String pushToken;

    public static PushTaskMessageRequest build(java.util.Map<String, ?> map) throws Exception {
        PushTaskMessageRequest self = new PushTaskMessageRequest();
        return TeaModel.build(map, self);
    }

    public PushTaskMessageRequest setPayload(PushTaskMessageRequestPayload payload) {
        this.payload = payload;
        return this;
    }
    public PushTaskMessageRequestPayload getPayload() {
        return this.payload;
    }

    public PushTaskMessageRequest setPushToken(String pushToken) {
        this.pushToken = pushToken;
        return this;
    }
    public String getPushToken() {
        return this.pushToken;
    }

    public static class PushTaskMessageRequestPayloadSpeak extends TeaModel {
        @NameInMap("Text")
        public String text;

        public static PushTaskMessageRequestPayloadSpeak build(java.util.Map<String, ?> map) throws Exception {
            PushTaskMessageRequestPayloadSpeak self = new PushTaskMessageRequestPayloadSpeak();
            return TeaModel.build(map, self);
        }

        public PushTaskMessageRequestPayloadSpeak setText(String text) {
            this.text = text;
            return this;
        }
        public String getText() {
            return this.text;
        }

    }

    public static class PushTaskMessageRequestPayloadUi extends TeaModel {
        @NameInMap("AppName")
        public String appName;

        @NameInMap("Content")
        public String content;

        @NameInMap("IconUrl")
        public String iconUrl;

        @NameInMap("Title")
        public String title;

        public static PushTaskMessageRequestPayloadUi build(java.util.Map<String, ?> map) throws Exception {
            PushTaskMessageRequestPayloadUi self = new PushTaskMessageRequestPayloadUi();
            return TeaModel.build(map, self);
        }

        public PushTaskMessageRequestPayloadUi setAppName(String appName) {
            this.appName = appName;
            return this;
        }
        public String getAppName() {
            return this.appName;
        }

        public PushTaskMessageRequestPayloadUi setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public PushTaskMessageRequestPayloadUi setIconUrl(String iconUrl) {
            this.iconUrl = iconUrl;
            return this;
        }
        public String getIconUrl() {
            return this.iconUrl;
        }

        public PushTaskMessageRequestPayloadUi setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

    public static class PushTaskMessageRequestPayload extends TeaModel {
        @NameInMap("Speak")
        public PushTaskMessageRequestPayloadSpeak speak;

        @NameInMap("Ui")
        public PushTaskMessageRequestPayloadUi ui;

        public static PushTaskMessageRequestPayload build(java.util.Map<String, ?> map) throws Exception {
            PushTaskMessageRequestPayload self = new PushTaskMessageRequestPayload();
            return TeaModel.build(map, self);
        }

        public PushTaskMessageRequestPayload setSpeak(PushTaskMessageRequestPayloadSpeak speak) {
            this.speak = speak;
            return this;
        }
        public PushTaskMessageRequestPayloadSpeak getSpeak() {
            return this.speak;
        }

        public PushTaskMessageRequestPayload setUi(PushTaskMessageRequestPayloadUi ui) {
            this.ui = ui;
            return this;
        }
        public PushTaskMessageRequestPayloadUi getUi() {
            return this.ui;
        }

    }

}
