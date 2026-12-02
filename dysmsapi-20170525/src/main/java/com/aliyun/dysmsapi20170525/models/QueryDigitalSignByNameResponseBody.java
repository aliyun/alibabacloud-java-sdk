// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class QueryDigitalSignByNameResponseBody extends TeaModel {
    /**
     * <p>The details of the access denial. This field is returned only when RAM authentication fails.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>The request status code. A value of OK indicates success, and other values indicate error codes.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <ul>
     * <li>gmtModified: The last modification time.</li>
     * <li>creator: The ID of the creator.</li>
     * <li>signName: The name of the SMS signature.</li>
     * <li>qualificationId: The qualification ID, which is the ID of the qualification created by using the API operation or the console.</li>
     * <li>signIndustry: The industry type. Valid values: 0: General (GENERAL). 1: E-commerce and retail (ECOMMERCE).</li>
     * <li>signVersion: The signature version. The number is updated upon version iteration. The current value is 1.</li>
     * <li>telecomRegisterStatus: The registration status with China Telecom. Valid values: 0: Registration failed. 3: Registration succeeded. -1: Registering. -2: Not registered.</li>
     * <li>signCode: The code of the SMS signature.</li>
     * <li>gmtCreate: The creation time.</li>
     * <li>signId: The signature ID, which is the unique identifier of the signature in the system.</li>
     * <li>mobileRegisterStatus: The registration status with China Mobile.</li>
     * <li>SignSource: The source of the signature. Valid values: 0: The full name or abbreviation of an enterprise or institution. 2: The full name or abbreviation of an app. 5: The full name or abbreviation of a trademark. 7: E-commerce or flagship store (this type can only be created by using the API operation).</li>
     * <li>mobileAvailableStatus: The availability on China Mobile. Valid values: 0: Unavailable. 1: Available. When creating a template or sending a digital SMS message, select an available signature whenever possible.</li>
     * <li>unicomRegisterStatus: The registration status with China Unicom. Valid values: 0: Registration failed. 3: Registration succeeded. -1: Registering. -2: Not registered.</li>
     * <li>unicomAvailableStatus: The availability on China Unicom. Valid values: 0: Unavailable. 1: Available. When creating a template or sending a digital SMS message, select an available signature whenever possible.</li>
     * <li>telecomAvailableStatus: The availability on China Telecom. Valid values: 0: Unavailable. 1: Available. When creating a template or sending a digital SMS message, select an available signature whenever possible.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;gmtModified&quot;:1770005896000,&quot;creator&quot;:&quot;UID:1498275912899720&quot;,&quot;signName&quot;:&quot;Rejection reason&quot;,&quot;qualificationId&quot;:2757722,&quot;qualificationVersion&quot;:1768974751432,&quot;signIndustry&quot;:0,&quot;registerStatueReason&quot;:{},&quot;signVersion&quot;:1,&quot;remark&quot;:&quot;&quot;,&quot;telecomRegisterStatus&quot;:-1,&quot;signCode&quot;:&quot;DIGSIGN_100000168688001_1769050485148_pYZu1&quot;,&quot;gmtCreate&quot;:1769050485000,&quot;signId&quot;:22784769,&quot;mobileRegisterStatus&quot;:-1,&quot;signSource&quot;:0,&quot;mobileAvailableStatus&quot;:0,&quot;attachmentList&quot;:[],&quot;unicomRegisterStatus&quot;:3,&quot;unicomAvailableStatus&quot;:1,&quot;signType&quot;:1,&quot;telecomAvailableStatus&quot;:0,&quot;extendMessage&quot;:&quot;{}&quot;}</p>
     */
    @NameInMap("Data")
    public java.util.Map<String, ?> data;

    /**
     * <p>The description of the status code.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>F655A8D5-B967-440B-8683-DAD6FF8DE990</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. Valid values: true: Successful. false: Failed.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static QueryDigitalSignByNameResponseBody build(java.util.Map<String, ?> map) throws Exception {
        QueryDigitalSignByNameResponseBody self = new QueryDigitalSignByNameResponseBody();
        return TeaModel.build(map, self);
    }

    public QueryDigitalSignByNameResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public QueryDigitalSignByNameResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public QueryDigitalSignByNameResponseBody setData(java.util.Map<String, ?> data) {
        this.data = data;
        return this;
    }
    public java.util.Map<String, ?> getData() {
        return this.data;
    }

    public QueryDigitalSignByNameResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public QueryDigitalSignByNameResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public QueryDigitalSignByNameResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
