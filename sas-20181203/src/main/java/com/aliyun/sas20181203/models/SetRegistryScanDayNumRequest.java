// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class SetRegistryScanDayNumRequest extends TeaModel {
    /**
     * <p>The ID of the resource folder member accounts (Alibaba Cloud account).</p>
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
     * <p>Specifies the number of days for the image scan scope.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ScanDayNum")
    public Integer scanDayNum;

    public static SetRegistryScanDayNumRequest build(java.util.Map<String, ?> map) throws Exception {
        SetRegistryScanDayNumRequest self = new SetRegistryScanDayNumRequest();
        return TeaModel.build(map, self);
    }

    public SetRegistryScanDayNumRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public SetRegistryScanDayNumRequest setScanDayNum(Integer scanDayNum) {
        this.scanDayNum = scanDayNum;
        return this;
    }
    public Integer getScanDayNum() {
        return this.scanDayNum;
    }

}
