// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class GetAklessTmpIdentityForPartnerRequest extends TeaModel {
    /**
     * <p>The source system code, which can be omitted. This field is reserved for future extensions. Currently, the credential retrieval role is selected based on RoleCode.</p>
     * 
     * <strong>example:</strong>
     * <p>clouddream</p>
     */
    @NameInMap("AppCode")
    public String appCode;

    /**
     * <p>The zero-trust role code, which is case-sensitive. The default code ai-website-clouddream-oem corresponds to the OEM role, and ai-website-clouddream-oem-provider corresponds to the OEM service provider role. Specify one code per request.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ai-website-clouddream-oem</p>
     */
    @NameInMap("RoleCode")
    public String roleCode;

    public static GetAklessTmpIdentityForPartnerRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAklessTmpIdentityForPartnerRequest self = new GetAklessTmpIdentityForPartnerRequest();
        return TeaModel.build(map, self);
    }

    public GetAklessTmpIdentityForPartnerRequest setAppCode(String appCode) {
        this.appCode = appCode;
        return this;
    }
    public String getAppCode() {
        return this.appCode;
    }

    public GetAklessTmpIdentityForPartnerRequest setRoleCode(String roleCode) {
        this.roleCode = roleCode;
        return this;
    }
    public String getRoleCode() {
        return this.roleCode;
    }

}
