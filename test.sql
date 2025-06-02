SELECT DISTINCT dp.name
FROM data_points dp
         JOIN data_frames df ON dp.data_frame_uuid = df.uuid
WHERE df.test_planed_test_uuid = 'ee70415f-ac32-485b-b94a-e5f85f2c28a1';



