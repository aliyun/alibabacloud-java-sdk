// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeMachineCanRebootRequest extends TeaModel {
    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The type of vulnerability that requires a restart to take effect. Valid values:</p>
     * <ul>
     * <li>cve: Linux system vulnerability</li>
     * <li>sys: Windows system vulnerability</li>
     * </ul>
     * <p>This parameter is required. If you do not specify this parameter, the service returns an HTTP 400 fault with the error message &quot;illegal parameter, param is type&quot;.</p>
     * 
     * <strong>example:</strong>
     * <p>sys</p>
     */
    @NameInMap("Type")
    public String type;

    /**
     * <p>The UUID of the machine to be restarted.</p>
     * <p>This parameter is required. If you do not specify this parameter, the service returns an HTTP 400 fault with the error message &quot;illegal parameter, param is uuid&quot;.</p>
     * 
     * <strong>example:</strong>
     * <p>5b268326-273e-44fc-a0e3-9482435c****</p>
     */
    @NameInMap("Uuid")
    public String uuid;

    public static DescribeMachineCanRebootRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeMachineCanRebootRequest self = new DescribeMachineCanRebootRequest();
        return TeaModel.build(map, self);
    }

    public DescribeMachineCanRebootRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public DescribeMachineCanRebootRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public DescribeMachineCanRebootRequest setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

}
