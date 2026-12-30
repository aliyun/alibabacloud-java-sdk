// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eiam_developerapi20220225.models;

import com.aliyun.tea.*;

public class ListAssumableCloudAccountRolesResponseBody extends TeaModel {
    /**
     * <p>The list of cloud roles on the current page. An empty array is returned if no matching roles are found.</p>
     */
    @NameInMap("entities")
    public java.util.List<ListAssumableCloudAccountRolesResponseBodyEntities> entities;

    /**
     * <p>The maximum number of roles to return per page. The actual number of roles returned on the current page is subject to the length of entities.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("maxResults")
    public Long maxResults;

    /**
     * <p>The pagination token for the next page. If this field is empty or not returned, it indicates that the last page has been reached.</p>
     * 
     * <strong>example:</strong>
     * <p>NTxxxxxexample</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The total number of records that meet the query conditions. For merged queries, this is the number of deduplicated roles.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("totalCount")
    public Long totalCount;

    public static ListAssumableCloudAccountRolesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAssumableCloudAccountRolesResponseBody self = new ListAssumableCloudAccountRolesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAssumableCloudAccountRolesResponseBody setEntities(java.util.List<ListAssumableCloudAccountRolesResponseBodyEntities> entities) {
        this.entities = entities;
        return this;
    }
    public java.util.List<ListAssumableCloudAccountRolesResponseBodyEntities> getEntities() {
        return this.entities;
    }

    public ListAssumableCloudAccountRolesResponseBody setMaxResults(Long maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Long getMaxResults() {
        return this.maxResults;
    }

    public ListAssumableCloudAccountRolesResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListAssumableCloudAccountRolesResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class ListAssumableCloudAccountRolesResponseBodyEntities extends TeaModel {
        /**
         * <p>The description of the managed cloud account. This field is empty if the description is not configured or obtained.</p>
         * 
         * <strong>example:</strong>
         * <p>Cloud account for the production environment</p>
         */
        @NameInMap("cloudAccountDescription")
        public String cloudAccountDescription;

        /**
         * <p>The ID of the managed cloud account in IDaaS. This is different from the account identifier assigned by the cloud provider.</p>
         * 
         * <strong>example:</strong>
         * <p>ca_01kmegjc11qa1txxxxx</p>
         */
        @NameInMap("cloudAccountId")
        public String cloudAccountId;

        /**
         * <p>The name of the managed cloud account configured in IDaaS. This field is empty if the name is not obtained.</p>
         * 
         * <strong>example:</strong>
         * <p>Production account</p>
         */
        @NameInMap("cloudAccountName")
        public String cloudAccountName;

        /**
         * <p>The description of the cloud role itself, which is independent of the permission template description. This field is empty if the description is not configured or obtained.</p>
         * 
         * <strong>example:</strong>
         * <p>Read-only role for the production environment</p>
         */
        @NameInMap("cloudAccountRoleDescription")
        public String cloudAccountRoleDescription;

        /**
         * <p>The unique identifier of the role on the cloud provider side. For Alibaba Cloud RAM roles, the role ARN is returned. Pass this value as is when exchanging for temporary access credentials.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::xxx:role/role-test</p>
         */
        @NameInMap("cloudAccountRoleExternalId")
        public String cloudAccountRoleExternalId;

        /**
         * <p>The ID of the cloud role in IDaaS. This field is used for deduplication during merged queries.</p>
         * 
         * <strong>example:</strong>
         * <p>carole_01kmek49aqxxxx</p>
         */
        @NameInMap("cloudAccountRoleId")
        public String cloudAccountRoleId;

        /**
         * <p>The name of the cloud role.</p>
         * 
         * <strong>example:</strong>
         * <p>role-test</p>
         */
        @NameInMap("cloudAccountRoleName")
        public String cloudAccountRoleName;

        /**
         * <p>The cloud provider to which the cloud account belongs. For example, alibaba_cloud indicates Alibaba Cloud, aws indicates AWS, and tencent_cloud indicates Tencent Cloud.</p>
         * 
         * <strong>example:</strong>
         * <p>alibaba_cloud</p>
         */
        @NameInMap("cloudAccountVendorType")
        public String cloudAccountVendorType;

        /**
         * <p>The description of the permission template associated with the role. This field is empty if the description is not configured or obtained.</p>
         * 
         * <strong>example:</strong>
         * <p>Allows viewing production environment resources</p>
         */
        @NameInMap("cloudPermissionTemplateDescription")
        public String cloudPermissionTemplateDescription;

        /**
         * <p>The ID of the permission template associated with the role. This field is empty if no template is associated or the association information is not obtained. An associated template does not mean that the current principal obtained authorization through this template.</p>
         * 
         * <strong>example:</strong>
         * <p>cpt_mkv7rgt4d7i4u7zqtzev2mxxxx</p>
         */
        @NameInMap("cloudPermissionTemplateId")
        public String cloudPermissionTemplateId;

        /**
         * <p>The name of the permission template associated with the role. This field is empty if no template is associated or the name is not obtained.</p>
         * 
         * <strong>example:</strong>
         * <p>Read-only template</p>
         */
        @NameInMap("cloudPermissionTemplateName")
        public String cloudPermissionTemplateName;

        /**
         * <p>Specifies whether the role is created by a permission template. true indicates that the role is created by a template, and false indicates that it is not. If this field is not returned or is empty, the creation method is unknown. This field cannot be used to determine how the current principal obtained the authorization.</p>
         */
        @NameInMap("createdByPermissionTemplate")
        public Boolean createdByPermissionTemplate;

        /**
         * <p>The status of the cloud role. enabled indicates that the role is enabled, and disabled indicates that the role is disabled. Disabled roles may appear in the list but cannot be used for credential exchange.</p>
         * 
         * <strong>example:</strong>
         * <p>enabled</p>
         */
        @NameInMap("status")
        public String status;

        public static ListAssumableCloudAccountRolesResponseBodyEntities build(java.util.Map<String, ?> map) throws Exception {
            ListAssumableCloudAccountRolesResponseBodyEntities self = new ListAssumableCloudAccountRolesResponseBodyEntities();
            return TeaModel.build(map, self);
        }

        public ListAssumableCloudAccountRolesResponseBodyEntities setCloudAccountDescription(String cloudAccountDescription) {
            this.cloudAccountDescription = cloudAccountDescription;
            return this;
        }
        public String getCloudAccountDescription() {
            return this.cloudAccountDescription;
        }

        public ListAssumableCloudAccountRolesResponseBodyEntities setCloudAccountId(String cloudAccountId) {
            this.cloudAccountId = cloudAccountId;
            return this;
        }
        public String getCloudAccountId() {
            return this.cloudAccountId;
        }

        public ListAssumableCloudAccountRolesResponseBodyEntities setCloudAccountName(String cloudAccountName) {
            this.cloudAccountName = cloudAccountName;
            return this;
        }
        public String getCloudAccountName() {
            return this.cloudAccountName;
        }

        public ListAssumableCloudAccountRolesResponseBodyEntities setCloudAccountRoleDescription(String cloudAccountRoleDescription) {
            this.cloudAccountRoleDescription = cloudAccountRoleDescription;
            return this;
        }
        public String getCloudAccountRoleDescription() {
            return this.cloudAccountRoleDescription;
        }

        public ListAssumableCloudAccountRolesResponseBodyEntities setCloudAccountRoleExternalId(String cloudAccountRoleExternalId) {
            this.cloudAccountRoleExternalId = cloudAccountRoleExternalId;
            return this;
        }
        public String getCloudAccountRoleExternalId() {
            return this.cloudAccountRoleExternalId;
        }

        public ListAssumableCloudAccountRolesResponseBodyEntities setCloudAccountRoleId(String cloudAccountRoleId) {
            this.cloudAccountRoleId = cloudAccountRoleId;
            return this;
        }
        public String getCloudAccountRoleId() {
            return this.cloudAccountRoleId;
        }

        public ListAssumableCloudAccountRolesResponseBodyEntities setCloudAccountRoleName(String cloudAccountRoleName) {
            this.cloudAccountRoleName = cloudAccountRoleName;
            return this;
        }
        public String getCloudAccountRoleName() {
            return this.cloudAccountRoleName;
        }

        public ListAssumableCloudAccountRolesResponseBodyEntities setCloudAccountVendorType(String cloudAccountVendorType) {
            this.cloudAccountVendorType = cloudAccountVendorType;
            return this;
        }
        public String getCloudAccountVendorType() {
            return this.cloudAccountVendorType;
        }

        public ListAssumableCloudAccountRolesResponseBodyEntities setCloudPermissionTemplateDescription(String cloudPermissionTemplateDescription) {
            this.cloudPermissionTemplateDescription = cloudPermissionTemplateDescription;
            return this;
        }
        public String getCloudPermissionTemplateDescription() {
            return this.cloudPermissionTemplateDescription;
        }

        public ListAssumableCloudAccountRolesResponseBodyEntities setCloudPermissionTemplateId(String cloudPermissionTemplateId) {
            this.cloudPermissionTemplateId = cloudPermissionTemplateId;
            return this;
        }
        public String getCloudPermissionTemplateId() {
            return this.cloudPermissionTemplateId;
        }

        public ListAssumableCloudAccountRolesResponseBodyEntities setCloudPermissionTemplateName(String cloudPermissionTemplateName) {
            this.cloudPermissionTemplateName = cloudPermissionTemplateName;
            return this;
        }
        public String getCloudPermissionTemplateName() {
            return this.cloudPermissionTemplateName;
        }

        public ListAssumableCloudAccountRolesResponseBodyEntities setCreatedByPermissionTemplate(Boolean createdByPermissionTemplate) {
            this.createdByPermissionTemplate = createdByPermissionTemplate;
            return this;
        }
        public Boolean getCreatedByPermissionTemplate() {
            return this.createdByPermissionTemplate;
        }

        public ListAssumableCloudAccountRolesResponseBodyEntities setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
