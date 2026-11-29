package com.faendir.awscdkkt.generated.services.networkfirewall

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.networkfirewall.CfnFirewallPolicy
import software.amazon.awscdk.services.networkfirewall.CfnFirewallPolicyProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnFirewallPolicy(
  id: String,
  props: CfnFirewallPolicyProps,
  initializer: @AwsCdkDsl CfnFirewallPolicy.() -> Unit = {},
): CfnFirewallPolicy = CfnFirewallPolicy(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnFirewallPolicy(id: String, initializer: @AwsCdkDsl CfnFirewallPolicy.Builder.() -> Unit = {}): CfnFirewallPolicy = CfnFirewallPolicy.Builder.create(this, id).apply(initializer).build()
