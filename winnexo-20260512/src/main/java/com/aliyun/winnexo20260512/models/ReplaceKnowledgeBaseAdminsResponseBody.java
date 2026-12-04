// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class ReplaceKnowledgeBaseAdminsResponseBody extends TeaModel {
    /**
     * <p>The response status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The creator.</p>
     */
    @NameInMap("creator")
    public ReplaceKnowledgeBaseAdminsResponseBodyCreator creator;

    /**
     * <p>The folder ID.</p>
     * 
     * <strong>example:</strong>
     * <p>kb_001</p>
     */
    @NameInMap("directoryId")
    public String directoryId;

    /**
     * <p>The effective approvers after user groups are expanded and deduplicated.</p>
     */
    @NameInMap("effectiveApprovers")
    public java.util.List<ReplaceKnowledgeBaseAdminsResponseBodyEffectiveApprovers> effectiveApprovers;

    /**
     * <p>The returned message.</p>
     * 
     * <strong>example:</strong>
     * <p>ok</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The configured administrator principals.</p>
     */
    @NameInMap("principals")
    public java.util.List<ReplaceKnowledgeBaseAdminsResponseBodyPrincipals> principals;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ReplaceKnowledgeBaseAdminsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ReplaceKnowledgeBaseAdminsResponseBody self = new ReplaceKnowledgeBaseAdminsResponseBody();
        return TeaModel.build(map, self);
    }

    public ReplaceKnowledgeBaseAdminsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ReplaceKnowledgeBaseAdminsResponseBody setCreator(ReplaceKnowledgeBaseAdminsResponseBodyCreator creator) {
        this.creator = creator;
        return this;
    }
    public ReplaceKnowledgeBaseAdminsResponseBodyCreator getCreator() {
        return this.creator;
    }

    public ReplaceKnowledgeBaseAdminsResponseBody setDirectoryId(String directoryId) {
        this.directoryId = directoryId;
        return this;
    }
    public String getDirectoryId() {
        return this.directoryId;
    }

    public ReplaceKnowledgeBaseAdminsResponseBody setEffectiveApprovers(java.util.List<ReplaceKnowledgeBaseAdminsResponseBodyEffectiveApprovers> effectiveApprovers) {
        this.effectiveApprovers = effectiveApprovers;
        return this;
    }
    public java.util.List<ReplaceKnowledgeBaseAdminsResponseBodyEffectiveApprovers> getEffectiveApprovers() {
        return this.effectiveApprovers;
    }

    public ReplaceKnowledgeBaseAdminsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ReplaceKnowledgeBaseAdminsResponseBody setPrincipals(java.util.List<ReplaceKnowledgeBaseAdminsResponseBodyPrincipals> principals) {
        this.principals = principals;
        return this;
    }
    public java.util.List<ReplaceKnowledgeBaseAdminsResponseBodyPrincipals> getPrincipals() {
        return this.principals;
    }

    public ReplaceKnowledgeBaseAdminsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ReplaceKnowledgeBaseAdminsResponseBodyCreator extends TeaModel {
        /**
         * <p>The mutable property.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("immutable")
        public Boolean immutable;

        /**
         * <p>The principal ID.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("principalId")
        public String principalId;

        /**
         * <p>The principal name.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhang San</p>
         */
        @NameInMap("principalName")
        public String principalName;

        /**
         * <p>The principal type.</p>
         * 
         * <strong>example:</strong>
         * <p>USER</p>
         */
        @NameInMap("principalType")
        public String principalType;

        /**
         * <p>The content of the readme file.</p>
         * 
         * <strong>example:</strong>
         * <p>CREATOR</p>
         */
        @NameInMap("source")
        public String source;

        public static ReplaceKnowledgeBaseAdminsResponseBodyCreator build(java.util.Map<String, ?> map) throws Exception {
            ReplaceKnowledgeBaseAdminsResponseBodyCreator self = new ReplaceKnowledgeBaseAdminsResponseBodyCreator();
            return TeaModel.build(map, self);
        }

        public ReplaceKnowledgeBaseAdminsResponseBodyCreator setImmutable(Boolean immutable) {
            this.immutable = immutable;
            return this;
        }
        public Boolean getImmutable() {
            return this.immutable;
        }

        public ReplaceKnowledgeBaseAdminsResponseBodyCreator setPrincipalId(String principalId) {
            this.principalId = principalId;
            return this;
        }
        public String getPrincipalId() {
            return this.principalId;
        }

        public ReplaceKnowledgeBaseAdminsResponseBodyCreator setPrincipalName(String principalName) {
            this.principalName = principalName;
            return this;
        }
        public String getPrincipalName() {
            return this.principalName;
        }

        public ReplaceKnowledgeBaseAdminsResponseBodyCreator setPrincipalType(String principalType) {
            this.principalType = principalType;
            return this;
        }
        public String getPrincipalType() {
            return this.principalType;
        }

        public ReplaceKnowledgeBaseAdminsResponseBodyCreator setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

    }

    public static class ReplaceKnowledgeBaseAdminsResponseBodyEffectiveApprovers extends TeaModel {
        /**
         * <p>The list of principal IDs that grant the permissions.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;10001&quot;,&quot;group-1&quot;]</p>
         */
        @NameInMap("sourcePrincipalIds")
        public java.util.List<String> sourcePrincipalIds;

        /**
         * <p>The user ID.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("userId")
        public Long userId;

        /**
         * <p>The username.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhang San</p>
         */
        @NameInMap("userName")
        public String userName;

        public static ReplaceKnowledgeBaseAdminsResponseBodyEffectiveApprovers build(java.util.Map<String, ?> map) throws Exception {
            ReplaceKnowledgeBaseAdminsResponseBodyEffectiveApprovers self = new ReplaceKnowledgeBaseAdminsResponseBodyEffectiveApprovers();
            return TeaModel.build(map, self);
        }

        public ReplaceKnowledgeBaseAdminsResponseBodyEffectiveApprovers setSourcePrincipalIds(java.util.List<String> sourcePrincipalIds) {
            this.sourcePrincipalIds = sourcePrincipalIds;
            return this;
        }
        public java.util.List<String> getSourcePrincipalIds() {
            return this.sourcePrincipalIds;
        }

        public ReplaceKnowledgeBaseAdminsResponseBodyEffectiveApprovers setUserId(Long userId) {
            this.userId = userId;
            return this;
        }
        public Long getUserId() {
            return this.userId;
        }

        public ReplaceKnowledgeBaseAdminsResponseBodyEffectiveApprovers setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public String getUserName() {
            return this.userName;
        }

    }

    public static class ReplaceKnowledgeBaseAdminsResponseBodyPrincipals extends TeaModel {
        /**
         * <p>The mutable property.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("immutable")
        public Boolean immutable;

        /**
         * <p>The employee ID of the person in charge. An empty value indicates that the person in charge is not modified.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("principalId")
        public String principalId;

        /**
         * <p>The principal name.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhang San</p>
         */
        @NameInMap("principalName")
        public String principalName;

        /**
         * <p>The principal type.</p>
         * 
         * <strong>example:</strong>
         * <p>USER</p>
         */
        @NameInMap("principalType")
        public String principalType;

        /**
         * <p>The source of the knowledge base.</p>
         * <p><strong>XMD</strong> represents a service group knowledge base.</p>
         * 
         * <strong>example:</strong>
         * <p>CREATOR</p>
         */
        @NameInMap("source")
        public String source;

        public static ReplaceKnowledgeBaseAdminsResponseBodyPrincipals build(java.util.Map<String, ?> map) throws Exception {
            ReplaceKnowledgeBaseAdminsResponseBodyPrincipals self = new ReplaceKnowledgeBaseAdminsResponseBodyPrincipals();
            return TeaModel.build(map, self);
        }

        public ReplaceKnowledgeBaseAdminsResponseBodyPrincipals setImmutable(Boolean immutable) {
            this.immutable = immutable;
            return this;
        }
        public Boolean getImmutable() {
            return this.immutable;
        }

        public ReplaceKnowledgeBaseAdminsResponseBodyPrincipals setPrincipalId(String principalId) {
            this.principalId = principalId;
            return this;
        }
        public String getPrincipalId() {
            return this.principalId;
        }

        public ReplaceKnowledgeBaseAdminsResponseBodyPrincipals setPrincipalName(String principalName) {
            this.principalName = principalName;
            return this;
        }
        public String getPrincipalName() {
            return this.principalName;
        }

        public ReplaceKnowledgeBaseAdminsResponseBodyPrincipals setPrincipalType(String principalType) {
            this.principalType = principalType;
            return this;
        }
        public String getPrincipalType() {
            return this.principalType;
        }

        public ReplaceKnowledgeBaseAdminsResponseBodyPrincipals setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

    }

}
