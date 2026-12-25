// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class CloneStandardGroupResponseBody extends TeaModel {
    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>403</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorMessage")
    public String errorMessage;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>34E01EDD-6A16-4CF0-9541-C644D1BE01AA</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The newly cloned rule set.</p>
     */
    @NameInMap("StandardGroup")
    public CloneStandardGroupResponseBodyStandardGroup standardGroup;

    /**
     * <p>Indicates whether the request is successful. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: The request is successful.</li>
     * <li><strong>false</strong>: The request fails.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static CloneStandardGroupResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CloneStandardGroupResponseBody self = new CloneStandardGroupResponseBody();
        return TeaModel.build(map, self);
    }

    public CloneStandardGroupResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public CloneStandardGroupResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public CloneStandardGroupResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CloneStandardGroupResponseBody setStandardGroup(CloneStandardGroupResponseBodyStandardGroup standardGroup) {
        this.standardGroup = standardGroup;
        return this;
    }
    public CloneStandardGroupResponseBodyStandardGroup getStandardGroup() {
        return this.standardGroup;
    }

    public CloneStandardGroupResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class CloneStandardGroupResponseBodyStandardGroup extends TeaModel {
        /**
         * <p>The DPI engine type of the instance. For more information about the valid values, see <a href="https://www.alibabacloud.com/help/en/dms/developer-reference/dbtype-parameter">DbType metric description</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>mysql</p>
         */
        @NameInMap("DbType")
        public String dbType;

        /**
         * <p>The description of the rule set.</p>
         * 
         * <strong>example:</strong>
         * <p>Group for instances in finance production environment</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The ID of the security rule set.</p>
         * 
         * <strong>example:</strong>
         * <p>41****</p>
         */
        @NameInMap("GroupId")
        public Long groupId;

        /**
         * <p>The control mode. Valid values:</p>
         * <ul>
         * <li><strong>NONE_CONTROL</strong>: Flexible management.</li>
         * <li><strong>STABLE</strong>: Stable change.</li>
         * <li><strong>COMMON</strong>: Security collaboration.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>COMMON</p>
         */
        @NameInMap("GroupMode")
        public String groupMode;

        /**
         * <p>The name of the rule set.</p>
         * 
         * <strong>example:</strong>
         * <p>finance-production</p>
         */
        @NameInMap("GroupName")
        public String groupName;

        /**
         * <p>The user ID of the last modifier.</p>
         * 
         * <strong>example:</strong>
         * <p>51****</p>
         */
        @NameInMap("LastModifierId")
        public Long lastModifierId;

        public static CloneStandardGroupResponseBodyStandardGroup build(java.util.Map<String, ?> map) throws Exception {
            CloneStandardGroupResponseBodyStandardGroup self = new CloneStandardGroupResponseBodyStandardGroup();
            return TeaModel.build(map, self);
        }

        public CloneStandardGroupResponseBodyStandardGroup setDbType(String dbType) {
            this.dbType = dbType;
            return this;
        }
        public String getDbType() {
            return this.dbType;
        }

        public CloneStandardGroupResponseBodyStandardGroup setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CloneStandardGroupResponseBodyStandardGroup setGroupId(Long groupId) {
            this.groupId = groupId;
            return this;
        }
        public Long getGroupId() {
            return this.groupId;
        }

        public CloneStandardGroupResponseBodyStandardGroup setGroupMode(String groupMode) {
            this.groupMode = groupMode;
            return this;
        }
        public String getGroupMode() {
            return this.groupMode;
        }

        public CloneStandardGroupResponseBodyStandardGroup setGroupName(String groupName) {
            this.groupName = groupName;
            return this;
        }
        public String getGroupName() {
            return this.groupName;
        }

        public CloneStandardGroupResponseBodyStandardGroup setLastModifierId(Long lastModifierId) {
            this.lastModifierId = lastModifierId;
            return this;
        }
        public Long getLastModifierId() {
            return this.lastModifierId;
        }

    }

}
