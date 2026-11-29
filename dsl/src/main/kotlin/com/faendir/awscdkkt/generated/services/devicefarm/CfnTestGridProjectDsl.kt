package com.faendir.awscdkkt.generated.services.devicefarm

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.devicefarm.CfnTestGridProject
import software.amazon.awscdk.services.devicefarm.CfnTestGridProjectProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnTestGridProject(
  id: String,
  props: CfnTestGridProjectProps,
  initializer: @AwsCdkDsl CfnTestGridProject.() -> Unit = {},
): CfnTestGridProject = CfnTestGridProject(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnTestGridProject(id: String, initializer: @AwsCdkDsl CfnTestGridProject.Builder.() -> Unit = {}): CfnTestGridProject = CfnTestGridProject.Builder.create(this, id).apply(initializer).build()
