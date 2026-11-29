package com.faendir.awscdkkt.generated.services.mpa

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.mpa.CfnApprovalTeam
import software.amazon.awscdk.services.mpa.CfnApprovalTeamProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnApprovalTeam(
  id: String,
  props: CfnApprovalTeamProps,
  initializer: @AwsCdkDsl CfnApprovalTeam.() -> Unit = {},
): CfnApprovalTeam = CfnApprovalTeam(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnApprovalTeam(id: String, initializer: @AwsCdkDsl CfnApprovalTeam.Builder.() -> Unit = {}): CfnApprovalTeam = CfnApprovalTeam.Builder.create(this, id).apply(initializer).build()
