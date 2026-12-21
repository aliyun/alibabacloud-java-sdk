// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.green20220926.models;

import com.aliyun.tea.*;

public class ListGuardAccessResponseBody extends TeaModel {
    /**
     * <p>The returned data.</p>
     * 
     * <strong>example:</strong>
     * <p>[]</p>
     */
    @NameInMap("Data")
    public java.util.List<ListGuardAccessResponseBodyData> data;

    /**
     * <p>The ID assigned by the backend to uniquely identify a request. You can use this ID to troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>01A29771-4439-539C-9958-D03852222EB0</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListGuardAccessResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListGuardAccessResponseBody self = new ListGuardAccessResponseBody();
        return TeaModel.build(map, self);
    }

    public ListGuardAccessResponseBody setData(java.util.List<ListGuardAccessResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListGuardAccessResponseBodyData> getData() {
        return this.data;
    }

    public ListGuardAccessResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListGuardAccessResponseBodyData extends TeaModel {
        /**
         * <p>The channel.</p>
         * 
         * <strong>example:</strong>
         * <p>bailian</p>
         */
        @NameInMap("Channel")
        public String channel;

        /**
         * <p>The detailed provisioning configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("Config")
        public java.util.Map<String, ?> config;

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-21 10:35:45</p>
         */
        @NameInMap("GmtCreate")
        public String gmtCreate;

        /**
         * <p>The time when the configuration was last modified.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-21 10:35:45</p>
         */
        @NameInMap("GmtModified")
        public String gmtModified;

        /**
         * <p>Indicates whether the configuration is the default value.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("IsDefault")
        public Boolean isDefault;

        /**
         * <p>The name.</p>
         * 
         * <strong>example:</strong>
         * <p>Model Studio default protection</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The ID of the provisioning configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>bailian_9dqbxzvbvv5g7xhg</p>
         */
        @NameInMap("TemplateId")
        public String templateId;

        /**
         * <p>The version number.</p>
         * 
         * <strong>example:</strong>
         * <p>1785898163</p>
         */
        @NameInMap("Version")
        public Integer version;

        public static ListGuardAccessResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListGuardAccessResponseBodyData self = new ListGuardAccessResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListGuardAccessResponseBodyData setChannel(String channel) {
            this.channel = channel;
            return this;
        }
        public String getChannel() {
            return this.channel;
        }

        public ListGuardAccessResponseBodyData setConfig(java.util.Map<String, ?> config) {
            this.config = config;
            return this;
        }
        public java.util.Map<String, ?> getConfig() {
            return this.config;
        }

        public ListGuardAccessResponseBodyData setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public ListGuardAccessResponseBodyData setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public ListGuardAccessResponseBodyData setIsDefault(Boolean isDefault) {
            this.isDefault = isDefault;
            return this;
        }
        public Boolean getIsDefault() {
            return this.isDefault;
        }

        public ListGuardAccessResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListGuardAccessResponseBodyData setTemplateId(String templateId) {
            this.templateId = templateId;
            return this;
        }
        public String getTemplateId() {
            return this.templateId;
        }

        public ListGuardAccessResponseBodyData setVersion(Integer version) {
            this.version = version;
            return this;
        }
        public Integer getVersion() {
            return this.version;
        }

    }

}
