package com.faendir.awscdkkt.generated.services.stepfunctions.tasks

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.stepfunctions.tasks.EmrModifyInstanceGroupByName
import software.amazon.awscdk.services.stepfunctions.tasks.EmrModifyInstanceGroupByNameProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.emrModifyInstanceGroupByName(
  id: String,
  props: EmrModifyInstanceGroupByNameProps,
  initializer: @AwsCdkDsl EmrModifyInstanceGroupByName.() -> Unit = {},
): EmrModifyInstanceGroupByName = EmrModifyInstanceGroupByName(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildEmrModifyInstanceGroupByName(id: String, initializer: @AwsCdkDsl EmrModifyInstanceGroupByName.Builder.() -> Unit = {}): EmrModifyInstanceGroupByName = EmrModifyInstanceGroupByName.Builder.create(this, id).apply(initializer).build()
