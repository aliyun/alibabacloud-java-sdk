// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class CreateVulAutoRepairConfigRequest extends TeaModel {
    /**
     * <p>The reason for adding the auto-fixable vulnerability.</p>
     * 
     * <strong>example:</strong>
     * <p>TestAutoRepair</p>
     */
    @NameInMap("Reason")
    public String reason;

    /**
     * <p>The ID of the member accounts (Alibaba Cloud account) in the resource folder.</p>
     * <blockquote>
     * <p>Invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The vulnerability type. Valid values:</p>
     * <ul>
     * <li><strong>cve</strong>: Linux software vulnerability</li>
     * <li><strong>sys</strong>: Windows system vulnerability</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cve</p>
     */
    @NameInMap("Type")
    public String type;

    /**
     * <p>The list of vulnerabilities that can be automatically fixed.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("VulAutoRepairConfigList")
    public java.util.List<CreateVulAutoRepairConfigRequestVulAutoRepairConfigList> vulAutoRepairConfigList;

    public static CreateVulAutoRepairConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateVulAutoRepairConfigRequest self = new CreateVulAutoRepairConfigRequest();
        return TeaModel.build(map, self);
    }

    public CreateVulAutoRepairConfigRequest setReason(String reason) {
        this.reason = reason;
        return this;
    }
    public String getReason() {
        return this.reason;
    }

    public CreateVulAutoRepairConfigRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public CreateVulAutoRepairConfigRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public CreateVulAutoRepairConfigRequest setVulAutoRepairConfigList(java.util.List<CreateVulAutoRepairConfigRequestVulAutoRepairConfigList> vulAutoRepairConfigList) {
        this.vulAutoRepairConfigList = vulAutoRepairConfigList;
        return this;
    }
    public java.util.List<CreateVulAutoRepairConfigRequestVulAutoRepairConfigList> getVulAutoRepairConfigList() {
        return this.vulAutoRepairConfigList;
    }

    public static class CreateVulAutoRepairConfigRequestVulAutoRepairConfigList extends TeaModel {
        /**
         * <p>The alias of the vulnerability.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CVE-2018-25032:zlib 1.2.11 memory corruption</p>
         */
        @NameInMap("AliasName")
        public String aliasName;

        /**
         * <p>The name of the vulnerability.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>anolisos:8.4:ANSA-2022:0001</p>
         */
        @NameInMap("Name")
        public String name;

        public static CreateVulAutoRepairConfigRequestVulAutoRepairConfigList build(java.util.Map<String, ?> map) throws Exception {
            CreateVulAutoRepairConfigRequestVulAutoRepairConfigList self = new CreateVulAutoRepairConfigRequestVulAutoRepairConfigList();
            return TeaModel.build(map, self);
        }

        public CreateVulAutoRepairConfigRequestVulAutoRepairConfigList setAliasName(String aliasName) {
            this.aliasName = aliasName;
            return this;
        }
        public String getAliasName() {
            return this.aliasName;
        }

        public CreateVulAutoRepairConfigRequestVulAutoRepairConfigList setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

}
