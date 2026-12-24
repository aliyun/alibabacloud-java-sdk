// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dm20151123.models;

import com.aliyun.tea.*;

public class ValidateEmailRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("AsyncOnRateLimit")
    public Boolean asyncOnRateLimit;

    /**
     * <p>Specifies whether to check the graylist. Default value: false. The result is asynchronously notified through EventBridge.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("CheckGraylist")
    public Boolean checkGraylist;

    /**
     * <p>The email address to be validated.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="mailto:xxx@yyy.com">xxx@yyy.com</a></p>
     */
    @NameInMap("Email")
    public String email;

    /**
     * <p>The check type. Valid values:</p>
     * <ul>
     * <li>FULL: enables all check capabilities, including SMTP probing. Because SMTP probing involves remote connections, the overall latency is high. This value is suitable for scenarios that are not sensitive to response time. A single check consumes one address validation quota. In this mode, the UNKNOWN status is not metered.</li>
     * <li>BASIC_ONLY: enables all check capabilities except SMTP probing, with low latency. This value is suitable for scenarios that are sensitive to response time, such as real-time validation of email addresses during registration to check whether the address is a disposable email or an abnormal address such as an MX forwarding address, to defend against batch registration by the cyber underground economy chain. A single check consumes one-third of an address validation quota. In this mode, the UNKNOWN status is metered.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>FULL</p>
     */
    @NameInMap("ProbeType")
    public String probeType;

    /**
     * <p>The timeout period for the check, in seconds. If this parameter is not specified or is set to 0, the default value is 20 seconds in FULL mode and 3 seconds in BASIC_ONLY mode. If a value from 1 to 20 is specified, the specified value is used. If a value greater than 20 is specified, 20 seconds is used. This value specifies the maximum wait time for the check. The check returns immediately if it completes early. Overhead such as quota checks is not included in the timeout period.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("Timeout")
    public Long timeout;

    public static ValidateEmailRequest build(java.util.Map<String, ?> map) throws Exception {
        ValidateEmailRequest self = new ValidateEmailRequest();
        return TeaModel.build(map, self);
    }

    public ValidateEmailRequest setAsyncOnRateLimit(Boolean asyncOnRateLimit) {
        this.asyncOnRateLimit = asyncOnRateLimit;
        return this;
    }
    public Boolean getAsyncOnRateLimit() {
        return this.asyncOnRateLimit;
    }

    public ValidateEmailRequest setCheckGraylist(Boolean checkGraylist) {
        this.checkGraylist = checkGraylist;
        return this;
    }
    public Boolean getCheckGraylist() {
        return this.checkGraylist;
    }

    public ValidateEmailRequest setEmail(String email) {
        this.email = email;
        return this;
    }
    public String getEmail() {
        return this.email;
    }

    public ValidateEmailRequest setProbeType(String probeType) {
        this.probeType = probeType;
        return this;
    }
    public String getProbeType() {
        return this.probeType;
    }

    public ValidateEmailRequest setTimeout(Long timeout) {
        this.timeout = timeout;
        return this;
    }
    public Long getTimeout() {
        return this.timeout;
    }

}
