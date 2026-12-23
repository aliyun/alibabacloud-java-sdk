// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class ListAuthorizedAgentsResponseBody extends TeaModel {
    /**
     * <p>The agent names.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;weather&quot;]</p>
     */
    @NameInMap("agentNames")
    public java.util.List<String> agentNames;

    /**
     * <p>The status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>与 agentNames 同序的授权数字员工展示信息</p>
     */
    @NameInMap("items")
    public java.util.List<ListAuthorizedAgentsResponseBodyItems> items;

    /**
     * <p>The status code description.</p>
     * 
     * <strong>example:</strong>
     * <p>ok</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListAuthorizedAgentsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAuthorizedAgentsResponseBody self = new ListAuthorizedAgentsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAuthorizedAgentsResponseBody setAgentNames(java.util.List<String> agentNames) {
        this.agentNames = agentNames;
        return this;
    }
    public java.util.List<String> getAgentNames() {
        return this.agentNames;
    }

    public ListAuthorizedAgentsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListAuthorizedAgentsResponseBody setItems(java.util.List<ListAuthorizedAgentsResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<ListAuthorizedAgentsResponseBodyItems> getItems() {
        return this.items;
    }

    public ListAuthorizedAgentsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListAuthorizedAgentsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListAuthorizedAgentsResponseBodyItems extends TeaModel {
        /**
         * <p>头像地址，未配置或有歧义时返回空字符串</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/avatar.png">https://example.com/avatar.png</a></p>
         */
        @NameInMap("avatarUrl")
        public String avatarUrl;

        /**
         * <p>展示名，缺失或有歧义时返回技术名</p>
         * 
         * <strong>example:</strong>
         * <p>销售助手</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>数字员工技术名</p>
         * 
         * <strong>example:</strong>
         * <p>sales</p>
         */
        @NameInMap("operatingObjectName")
        public String operatingObjectName;

        public static ListAuthorizedAgentsResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            ListAuthorizedAgentsResponseBodyItems self = new ListAuthorizedAgentsResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public ListAuthorizedAgentsResponseBodyItems setAvatarUrl(String avatarUrl) {
            this.avatarUrl = avatarUrl;
            return this;
        }
        public String getAvatarUrl() {
            return this.avatarUrl;
        }

        public ListAuthorizedAgentsResponseBodyItems setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public ListAuthorizedAgentsResponseBodyItems setOperatingObjectName(String operatingObjectName) {
            this.operatingObjectName = operatingObjectName;
            return this;
        }
        public String getOperatingObjectName() {
            return this.operatingObjectName;
        }

    }

}
