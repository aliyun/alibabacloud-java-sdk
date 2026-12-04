// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eas20210701.models;

import com.aliyun.tea.*;

public class CreateFaultInjectionRequest extends TeaModel {
    /**
     * <p>Detailed parameters for each fault type:</p>
     * <ol>
     * <li>CpuFullloadTask (CPU full load)
     * <code>{   &quot;FaultType&quot;: &quot;CpuFullloadTask&quot;,   &quot;FaultArgs&quot;: {  &quot;FaultAction&quot;: &quot;fullload&quot;,  &quot;CpuPercent&quot;: 50   } }</code></li>
     * <li>MemLoadTask (Memory load)
     * <code>{   &quot;FaultType&quot;: &quot;MemLoadTask&quot;,   &quot;FaultArgs&quot;: {  &quot;FaultAction&quot;: &quot;load&quot;,  &quot;MemPercent&quot;: 80   } }</code></li>
     * <li>NetworkTask (Network fault)
     * 3.a. NetworkDelayAction (Network delay)
     * <code>{   &quot;FaultType&quot;: &quot;NetworkTask&quot;,   &quot;FaultArgs&quot;: {  &quot;FaultAction&quot;: &quot;delay&quot;,  &quot;Time&quot;: 3000,  &quot;Offset&quot;: 100   } }</code>
     * 3.b. NetworkCorruptAction (Network packet corruption)
     * <code>{   &quot;FaultType&quot;: &quot;NetworkTask&quot;,   &quot;FaultArgs&quot;: {  &quot;FaultAction&quot;: &quot;corrupt&quot;,  &quot;Percent&quot;: 50   } }</code>
     * 3.c. NetworkLossAction (Network packet loss)
     * <code>{   &quot;FaultType&quot;: &quot;NetworkTask&quot;,   &quot;FaultArgs&quot;: {  &quot;FaultAction&quot;: &quot;loss&quot;,  &quot;Percent&quot;: 30   } }</code></li>
     * <li>DiskBurnTask (Disk read/write fault)
     * <code>{   &quot;FaultType&quot;: &quot;DiskBurnTask&quot;,   &quot;FaultArgs&quot;: {  &quot;FaultAction&quot;: &quot;burn&quot;,  &quot;Read&quot;: true,  &quot;Write&quot;: true,  &quot;Size&quot;: 100   } }</code></li>
     * <li>DiskFillTask (Disk fill fault)
     * <code>{   &quot;FaultType&quot;: &quot;DiskFillTask&quot;,   &quot;FaultArgs&quot;: {  &quot;FaultAction&quot;: &quot;fill&quot;,  &quot;Percent&quot;: 80   } }</code></li>
     * </ol>
     * 
     * <strong>example:</strong>
     * <p>{
     *   &quot;FaultType&quot;: &quot;DiskFillTask&quot;,
     *   &quot;FaultArgs&quot;: {
     *     &quot;FaultAction&quot;: &quot;fill&quot;,
     *     &quot;Percent&quot;: 80
     *   }
     * }</p>
     */
    @NameInMap("FaultArgs")
    public Object faultArgs;

    /**
     * <p>The fault type.
     * Device faults: 1. CPU full load; 2. Memory load; 3. Network fault; 4. Disk read/write stress; 5. Disk fill.</p>
     * 
     * <strong>example:</strong>
     * <p>CpuFullloadTask</p>
     */
    @NameInMap("FaultType")
    public String faultType;

    public static CreateFaultInjectionRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateFaultInjectionRequest self = new CreateFaultInjectionRequest();
        return TeaModel.build(map, self);
    }

    public CreateFaultInjectionRequest setFaultArgs(Object faultArgs) {
        this.faultArgs = faultArgs;
        return this;
    }
    public Object getFaultArgs() {
        return this.faultArgs;
    }

    public CreateFaultInjectionRequest setFaultType(String faultType) {
        this.faultType = faultType;
        return this;
    }
    public String getFaultType() {
        return this.faultType;
    }

}
