package com.faendir.awscdkkt.generated.services.fms

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.fms.CfnApplicationsList
import software.amazon.awscdk.services.fms.CfnApplicationsListProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnApplicationsList(
  id: String,
  props: CfnApplicationsListProps,
  initializer: @AwsCdkDsl CfnApplicationsList.() -> Unit = {},
): CfnApplicationsList = CfnApplicationsList(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnApplicationsList(id: String, initializer: @AwsCdkDsl CfnApplicationsList.Builder.() -> Unit = {}): CfnApplicationsList = CfnApplicationsList.Builder.create(this, id).apply(initializer).build()
