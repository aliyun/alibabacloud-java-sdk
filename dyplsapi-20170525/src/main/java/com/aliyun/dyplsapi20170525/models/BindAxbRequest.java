// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dyplsapi20170525.models;

import com.aliyun.tea.*;

public class BindAxbRequest extends TeaModel {
    /**
     * <p>The ID of the ASR model. Valid values:</p>
     * <ul>
     * <li><p>7ee372834d2f4cc7ac0d0ab2d0ae1aac: General-Telephone-Mandarin Chinese model ID.</p>
     * </li>
     * <li><p>9b4afe3d224e4fa3bf963697113e2f77: General-Telephone-Cantonese model ID.</p>
     * </li>
     * <li><p>3655a6cb94764145a1f9a38a3c3b3b4b: General-Telephone-Regional Accent model ID.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>7ee372834d2f4cc7ac0d0ab2d0ae1aac</p>
     */
    @NameInMap("ASRModelId")
    public String ASRModelId;

    /**
     * <p>Specifies whether to enable the Automatic Speech Recognition (ASR) feature. Valid values:</p>
     * <ul>
     * <li><strong>false</strong>: Disables the ASR feature. This is the default value.</li>
     * <li><strong>true</strong>: Enables the ASR feature.</li>
     * </ul>
     * <blockquote>
     * <p>After you enable this feature, speech in a call can be converted to text. You can obtain the text content along with the recording file. You can download the speech-to-text results in the call records. The text results are billed at CNY 0.060 per minute.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ASRStatus")
    public Boolean ASRStatus;

    /**
     * <p>The number display logic in the binding relationship. Set the value to <strong>1</strong>, which indicates that both the caller and the callee see the intermediate Number X.</p>
     * <blockquote>
     * <p>Due to carrier regulatory restrictions, the setting to display the real number during a call does not take effect.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CallDisplayType")
    public Integer callDisplayType;

    /**
     * <p>The status of the single call restriction. Valid values:</p>
     * <ul>
     * <li><strong>CONTROL_AX_DISABLE</strong>: Number A cannot call Number X.</li>
     * <li><strong>CONTROL_BX_DISABLE</strong>: Number B cannot call Number X.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>CONTROL_AX_DISABLE</p>
     */
    @NameInMap("CallRestrict")
    public String callRestrict;

    /**
     * <p>The ringback duration. Unit: seconds. Valid values: 5 to 20.</p>
     * 
     * <strong>example:</strong>
     * <p>15</p>
     */
    @NameInMap("CallTimeout")
    public Integer callTimeout;

    /**
     * <p>The Dual-Tone Multi-Frequency (DTMF) key configuration. This parameter is used when binding an AXB intermediate number. You can configure the following items:</p>
     * <ul>
     * <li>endCallIvrPhoneNo: The playback target, Number A or Number B.</li>
     * <li>waitingDtmfTime: The maximum waiting duration after the first audio file is played. The maximum duration is 30 seconds.</li>
     * <li>maxLoop  dtmf: The maximum number of times the first audio file is looped when the key press does not match. The maximum number of loops is 5.</li>
     * <li>step1File: The name of the first audio file.</li>
     * <li>step2File: The name of the second audio file.</li>
     * <li>validKey: The valid key values. For example, 1,2 allows only two valid key values, separated by a comma (,).</li>
     * <li>waitingEndCall: The carrier hang-up waiting duration. The maximum waiting duration is 10 seconds.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;endCallIvrPhoneNo&quot;:&quot;A&quot;,
     *     &quot;waitingDtmfTime&quot;:10,
     *     &quot;maxLoop&quot;:3,
     *     &quot;step1File&quot;:&quot;62ab72f8-4750-4234-859e-e8d678c0cad3-flow_tts_test_1.wav&quot;,
     *     &quot;step2File&quot;:&quot;62ab72f8-4750-4234-859e-e8d678c0cad3-flow_tts_test_2.wav&quot;,
     *     &quot;validKey&quot;:&quot;1,2&quot;,
     *     &quot;waitingEndCall&quot;:2
     * }</p>
     */
    @NameInMap("DtmfConfig")
    public String dtmfConfig;

    /**
     * <p>The specified city for selecting Number X.</p>
     * <blockquote>
     * <ul>
     * <li>If the specified number pool does not have a Number X in the specified city, or if the <strong>ExpectCity</strong> parameter is not specified, the system randomly assigns a number from another city in the specified number pool as Number X.</li>
     * <li>If the Number X allocation mode is set to <strong>strict match mode</strong>, the system assigns a number from the city to which Number A belongs by default. If no number is available in that city, the binding fails. For more information about the number allocation mode, see <a href="https://www.alibabacloud.com/help/en/pnp/user-guide/manage-phone-number-pools#section-st9-xl1-l3c">Configure a number pool</a>.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>Beijing</p>
     */
    @NameInMap("ExpectCity")
    public String expectCity;

    /**
     * <p>The expiration time of the number binding.</p>
     * <blockquote>
     * <ul>
     * <li>The expiration time must be at least 1 minute later than the current binding time, accurate to seconds.</li>
     * <li>You can manually unbind the numbers at any time before the binding expires.</li>
     * <li>If you unbind the numbers during an active call, the current call is not affected.</li>
     * </ul>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2021-09-05 12:00:00</p>
     */
    @NameInMap("Expiration")
    public String expiration;

    /**
     * <p>Specifies whether to enable the call recording feature. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Enables call recording.</li>
     * <li><strong>false</strong>: Disables call recording. This is the default value.</li>
     * </ul>
     * <blockquote>
     * <p>After you enable the call recording feature, you can play and download voice files in the call records. Recording files are billed at CNY 0.010 per minute.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IsRecordingEnabled")
    public Boolean isRecordingEnabled;

    /**
     * <p>The external business extension field. This parameter is returned in the receipt message of the call record.</p>
     * 
     * <strong>example:</strong>
     * <p>abcdef</p>
     */
    @NameInMap("OutId")
    public String outId;

    /**
     * <p>The external business ID.</p>
     * 
     * <strong>example:</strong>
     * <p>34553330****</p>
     */
    @NameInMap("OutOrderId")
    public String outOrderId;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>Number A of the AXB intermediate number.</p>
     * <blockquote>
     * <ul>
     * <li>Number A can be a <strong>mobile phone number</strong> or a <strong>landline number</strong>. For a landline number, include the area code without a hyphen between the area code and the landline number.</li>
     * <li>If your business requires modifying a bound number, you can call the <a href="https://help.aliyun.com/document_detail/110253.html">UpdateSubscription</a> operation. You can bind or unbind numbers in the console, but modifying bound numbers is not supported in the console.</li>
     * </ul>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>139****0000</p>
     */
    @NameInMap("PhoneNoA")
    public String phoneNoA;

    /**
     * <p>Number B of the AXB intermediate number.</p>
     * <blockquote>
     * <ul>
     * <li>Number B can be a <strong>mobile phone number</strong> or a <strong>landline number</strong>. For a landline number, include the area code without a hyphen between the area code and the landline number.</li>
     * <li>If your business requires modifying a bound number, you can call the <a href="https://help.aliyun.com/document_detail/110253.html">UpdateSubscription</a> operation. You can bind or unbind numbers in the console, but modifying bound numbers is not supported in the console.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>136****0000</p>
     */
    @NameInMap("PhoneNoB")
    public String phoneNoB;

    /**
     * <p>Number X of the AXB intermediate number.</p>
     * <p>Number X is a <a href="https://dyplsnext.console.aliyun.com/numberbuy">private number that you have purchased</a> in the console.</p>
     * <blockquote>
     * <ul>
     * <li>If you do not specify Number X, the system randomly selects a number from the specified number pool based on the <strong>ExpectCity</strong> parameter value as Number X.</li>
     * <li>If the specified number pool does not have a Number X in the specified city, or if the <strong>ExpectCity</strong> parameter is not specified, the system randomly assigns a number from another city in the specified number pool as Number X.</li>
     * <li>If the Number X allocation mode is set to <strong>strict match mode</strong>, the system assigns a number from the city to which Number A belongs by default. If no number is available in that city, the binding fails. For more information about the number allocation mode, see <a href="https://www.alibabacloud.com/help/en/pnp/user-guide/manage-phone-number-pools#section-st9-xl1-l3c">Configure a number pool</a>.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>171****1893</p>
     */
    @NameInMap("PhoneNoX")
    public String phoneNoX;

    /**
     * <p>The key of the number pool.</p>
     * <blockquote>
     * <p>You can obtain the <strong>number pool key</strong> on the <a href="https://dyplsnext.console.aliyun.com/number-pool">Number Pool Management</a> page in the Phone Number privacy protection console.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>FC10000016848****</p>
     */
    @NameInMap("PoolKey")
    public String poolKey;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The color ringtone configuration. After the AXB intermediate number is attached, this parameter specifies the enterprise color ringtone played when Number X is called. You must specify the <strong>ringtone field</strong> and the <strong>color ringtone encoding</strong> for this parameter.</p>
     * <p><strong>Ringtone fields</strong>:</p>
     * <ul>
     * <li>AXBRing_A: The ringtone Settings before Number A calls Number X and the call is connected.</li>
     * <li>AXBRing_B: The ringtone Settings before Number B calls Number X and the call is connected.</li>
     * <li>AXBRing_A_PICKUP: The ringtone Settings after Number A calls Number X and the call is connected.</li>
     * <li>AXBRing_B_PICKUP: The ringtone Settings after Number B calls Number X and the call is connected.</li>
     * </ul>
     * <p><strong>Color ringtone encoding</strong>: You can obtain the enterprise color ringtone encoding on the <a href="https://dyplsnext.console.aliyun.com/number-pool/ringtone?resType=1">Enterprise Color Ringtone Management</a> page in the Phone Number privacy protection console.</p>
     * <p><strong>Example</strong>: To set the ringtone before Number B calls Number X and the call is connected, enter &quot;AXBRing_B&quot;: &quot;1000****1&quot;.</p>
     * <blockquote>
     * <p>The enterprise color ringtone configured at the attachment level takes precedence. If it is not configured or does not take effect, the color ringtone configured at the number pool level is used.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>{
     *       &quot;AXBRing_B&quot;: &quot;1000<strong><strong>1&quot;,
     *       &quot;AXBRing_A&quot;: &quot;1000</strong></strong>1&quot;
     * }</p>
     */
    @NameInMap("RingConfig")
    public String ringConfig;

    public static BindAxbRequest build(java.util.Map<String, ?> map) throws Exception {
        BindAxbRequest self = new BindAxbRequest();
        return TeaModel.build(map, self);
    }

    public BindAxbRequest setASRModelId(String ASRModelId) {
        this.ASRModelId = ASRModelId;
        return this;
    }
    public String getASRModelId() {
        return this.ASRModelId;
    }

    public BindAxbRequest setASRStatus(Boolean ASRStatus) {
        this.ASRStatus = ASRStatus;
        return this;
    }
    public Boolean getASRStatus() {
        return this.ASRStatus;
    }

    public BindAxbRequest setCallDisplayType(Integer callDisplayType) {
        this.callDisplayType = callDisplayType;
        return this;
    }
    public Integer getCallDisplayType() {
        return this.callDisplayType;
    }

    public BindAxbRequest setCallRestrict(String callRestrict) {
        this.callRestrict = callRestrict;
        return this;
    }
    public String getCallRestrict() {
        return this.callRestrict;
    }

    public BindAxbRequest setCallTimeout(Integer callTimeout) {
        this.callTimeout = callTimeout;
        return this;
    }
    public Integer getCallTimeout() {
        return this.callTimeout;
    }

    public BindAxbRequest setDtmfConfig(String dtmfConfig) {
        this.dtmfConfig = dtmfConfig;
        return this;
    }
    public String getDtmfConfig() {
        return this.dtmfConfig;
    }

    public BindAxbRequest setExpectCity(String expectCity) {
        this.expectCity = expectCity;
        return this;
    }
    public String getExpectCity() {
        return this.expectCity;
    }

    public BindAxbRequest setExpiration(String expiration) {
        this.expiration = expiration;
        return this;
    }
    public String getExpiration() {
        return this.expiration;
    }

    public BindAxbRequest setIsRecordingEnabled(Boolean isRecordingEnabled) {
        this.isRecordingEnabled = isRecordingEnabled;
        return this;
    }
    public Boolean getIsRecordingEnabled() {
        return this.isRecordingEnabled;
    }

    public BindAxbRequest setOutId(String outId) {
        this.outId = outId;
        return this;
    }
    public String getOutId() {
        return this.outId;
    }

    public BindAxbRequest setOutOrderId(String outOrderId) {
        this.outOrderId = outOrderId;
        return this;
    }
    public String getOutOrderId() {
        return this.outOrderId;
    }

    public BindAxbRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public BindAxbRequest setPhoneNoA(String phoneNoA) {
        this.phoneNoA = phoneNoA;
        return this;
    }
    public String getPhoneNoA() {
        return this.phoneNoA;
    }

    public BindAxbRequest setPhoneNoB(String phoneNoB) {
        this.phoneNoB = phoneNoB;
        return this;
    }
    public String getPhoneNoB() {
        return this.phoneNoB;
    }

    public BindAxbRequest setPhoneNoX(String phoneNoX) {
        this.phoneNoX = phoneNoX;
        return this;
    }
    public String getPhoneNoX() {
        return this.phoneNoX;
    }

    public BindAxbRequest setPoolKey(String poolKey) {
        this.poolKey = poolKey;
        return this;
    }
    public String getPoolKey() {
        return this.poolKey;
    }

    public BindAxbRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public BindAxbRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public BindAxbRequest setRingConfig(String ringConfig) {
        this.ringConfig = ringConfig;
        return this;
    }
    public String getRingConfig() {
        return this.ringConfig;
    }

}
