// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class CheckRamRoleRequest extends TeaModel {
    /**
     * <p>The check mode flag. Pass this query parameter to select the role check operation.</p>
     * 
     * <strong>example:</strong>
     * <p>NoUse</p>
     */
    @NameInMap("check")
    public String check;

    public static CheckRamRoleRequest build(java.util.Map<String, ?> map) throws Exception {
        CheckRamRoleRequest self = new CheckRamRoleRequest();
        return TeaModel.build(map, self);
    }

    public CheckRamRoleRequest setCheck(String check) {
        this.check = check;
        return this;
    }
    public String getCheck() {
        return this.check;
    }

}
